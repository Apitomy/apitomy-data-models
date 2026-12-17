package io.apitomy.datamodels;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.node.ObjectNode;

import io.apitomy.datamodels.models.Components;
import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.Info;
import io.apitomy.datamodels.models.ModelType;
import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.Parameter;
import io.apitomy.datamodels.models.RequestBody;
import io.apitomy.datamodels.models.Schema;
import io.apitomy.datamodels.models.arazzo.ArazzoCriterion;
import io.apitomy.datamodels.models.arazzo.ArazzoCriterionExpressionType;
import io.apitomy.datamodels.models.arazzo.ArazzoExpressionType;
import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.models.arazzo.ArazzoParameter;
import io.apitomy.datamodels.models.arazzo.ArazzoPayloadReplacement;
import io.apitomy.datamodels.models.arazzo.ArazzoReusable;
import io.apitomy.datamodels.models.arazzo.ArazzoSelector;
import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.models.arazzo.v1x.v10.Arazzo10Document;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Document;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Step;
import io.apitomy.datamodels.models.util.JsonUtil;
import io.apitomy.datamodels.models.visitors.CombinedVisitorAdapter;
import io.apitomy.datamodels.paths.NodePath;
import io.apitomy.datamodels.refs.ReferenceUtil;
import io.apitomy.datamodels.util.ModelTypeUtil;

/**
 * Unit tests for Arazzo 1.0 and 1.1 data-model support: model type detection,
 * traversal, $components.* reference resolution, and node paths.
 */
public class ArazzoTest {

    private static final String SAMPLE_ARAZZO_10 = """
            {
                "arazzo": "1.0.1",
                "info": {
                    "title": "Pet Workflow",
                    "version": "1.0.0"
                },
                "sourceDescriptions": [
                    {
                        "name": "petstore",
                        "url": "https://api.example.com/petstore.yaml",
                        "type": "openapi"
                    }
                ],
                "workflows": [
                    {
                        "workflowId": "orderPet",
                        "inputs": {
                            "$ref": "#/components/inputs/orderInput"
                        },
                        "steps": [
                            {
                                "stepId": "createOrder",
                                "operationId": "placeOrder",
                                "parameters": [
                                    {
                                        "name": "petId",
                                        "in": "path",
                                        "value": "$inputs.petId"
                                    },
                                    {
                                        "reference": "$components.parameters.my.org.page",
                                        "value": 1
                                    }
                                ],
                                "requestBody": {
                                    "contentType": "application/json",
                                    "payload": {"petId": 1},
                                    "replacements": [
                                        {
                                            "target": "/petId",
                                            "value": "$inputs.petId"
                                        }
                                    ]
                                },
                                "successCriteria": [
                                    {
                                        "context": "$response.body",
                                        "condition": "$.id",
                                        "type": {
                                            "type": "jsonpath",
                                            "version": "draft-goessner-dispatch-jsonpath-00"
                                        }
                                    }
                                ],
                                "onSuccess": [
                                    {
                                        "reference": "$components.successActions.done"
                                    }
                                ],
                                "onFailure": [
                                    {
                                        "reference": "$components.failureActions.retry"
                                    }
                                ],
                                "outputs": {
                                    "orderId": "$response.body#/id"
                                }
                            }
                        ]
                    }
                ],
                "components": {
                    "inputs": {
                        "orderInput": {
                            "type": "object",
                            "properties": {
                                "petId": {"type": "integer"}
                            }
                        }
                    },
                    "parameters": {
                        "my.org.page": {
                            "name": "page",
                            "in": "query",
                            "value": 1
                        }
                    },
                    "successActions": {
                        "done": {
                            "name": "done",
                            "type": "end"
                        }
                    },
                    "failureActions": {
                        "retry": {
                            "name": "retry",
                            "type": "retry",
                            "retryLimit": 2
                        }
                    }
                }
            }
            """;

    private static final String SAMPLE_ARAZZO_11 = """
            {
                "arazzo": "1.1.0",
                "$self": "https://api.example.com/workflows/async.json",
                "info": {
                    "title": "Async Workflow",
                    "version": "1.1.0"
                },
                "sourceDescriptions": [
                    {
                        "name": "events",
                        "url": "./events.asyncapi.yaml",
                        "type": "asyncapi"
                    }
                ],
                "workflows": [
                    {
                        "workflowId": "asyncOrder",
                        "steps": [
                            {
                                "stepId": "waitConfirm",
                                "channelPath": "{$sourceDescriptions.events.url}#/channels/orders",
                                "action": "receive",
                                "timeout": 5000,
                                "outputs": {
                                    "orderId": {
                                        "context": "$message.payload",
                                        "selector": "$.orderId",
                                        "type": {
                                            "type": "jsonpath",
                                            "version": "rfc9535"
                                        }
                                    }
                                }
                            }
                        ]
                    }
                ]
            }
            """;

    @Test
    public void testModelTypeDetection() {
        Assertions.assertEquals(ModelType.ARAZZO10,
                ModelTypeDetector.discoverModelType((ObjectNode) JsonUtil.parseJSON("{\"arazzo\": \"1.0.0\"}")));
        Assertions.assertEquals(ModelType.ARAZZO10,
                ModelTypeDetector.discoverModelType((ObjectNode) JsonUtil.parseJSON("{\"arazzo\": \"1.0.1\"}")));
        Assertions.assertEquals(ModelType.ARAZZO11,
                ModelTypeDetector.discoverModelType((ObjectNode) JsonUtil.parseJSON("{\"arazzo\": \"1.1.0\"}")));

        Assertions.assertThrows(UnsupportedModelTypeException.class, () ->
                ModelTypeDetector.discoverModelType((ObjectNode) JsonUtil.parseJSON("{\"arazzo\": \"2.0.0\"}")));
        Assertions.assertThrows(UnsupportedModelTypeException.class, () ->
                ModelTypeDetector.discoverModelType((ObjectNode) JsonUtil.parseJSON("{\"arazzo\": \"1.2.0\"}")));
    }

    @Test
    public void testCreateDocumentAndModelTypeUtil() {
        Arazzo10Document doc10 = (Arazzo10Document) Library.createDocument(ModelType.ARAZZO10);
        Assertions.assertEquals("1.0.1", doc10.getArazzo());
        Assertions.assertEquals(ModelType.ARAZZO10, doc10.root().modelType());
        Assertions.assertTrue(ModelTypeUtil.isArazzoModel(doc10));
        Assertions.assertTrue(ModelTypeUtil.isArazzo10Model(doc10));
        Assertions.assertFalse(ModelTypeUtil.isArazzo11Model(doc10));
        Assertions.assertEquals("arazzo", ModelTypeUtil.getVersionPropertyName(ModelType.ARAZZO10));
        Assertions.assertEquals("1.0.1", ModelTypeUtil.getVersion(ModelType.ARAZZO10));

        Arazzo11Document doc11 = (Arazzo11Document) Library.createDocument(ModelType.ARAZZO11);
        Assertions.assertEquals("1.1.0", doc11.getArazzo());
        Assertions.assertEquals(ModelType.ARAZZO11, doc11.root().modelType());
        Assertions.assertTrue(ModelTypeUtil.isArazzoModel(doc11));
        Assertions.assertFalse(ModelTypeUtil.isArazzo10Model(doc11));
        Assertions.assertTrue(ModelTypeUtil.isArazzo11Model(doc11));
        Assertions.assertEquals("arazzo", ModelTypeUtil.getVersionPropertyName(ModelType.ARAZZO11));
        Assertions.assertEquals("1.1.0", ModelTypeUtil.getVersion(ModelType.ARAZZO11));
    }

    @Test
    public void testTraversalVisitsAllArazzo10Nodes() {
        Document doc = Library.readDocumentFromJSONString(SAMPLE_ARAZZO_10);
        List<String> visited = new ArrayList<>();
        Library.visitTree(doc, new CombinedVisitorAdapter() {
            @Override public void visitDocument(Document node) { visited.add("Document"); }
            @Override public void visitInfo(Info node) { visited.add("Info"); }
            @Override public void visitSourceDescription(ArazzoSourceDescription node) { visited.add("SourceDescription"); }
            @Override public void visitWorkflow(ArazzoWorkflow node) { visited.add("Workflow"); }
            @Override public void visitStep(ArazzoStep node) { visited.add("Step"); }
            @Override public void visitParameter(Parameter node) { visited.add("Parameter"); }
            @Override public void visitReusable(ArazzoReusable node) { visited.add("Reusable"); }
            @Override public void visitRequestBody(RequestBody node) { visited.add("RequestBody"); }
            @Override public void visitPayloadReplacement(ArazzoPayloadReplacement node) { visited.add("PayloadReplacement"); }
            @Override public void visitCriterion(ArazzoCriterion node) { visited.add("Criterion"); }
            @Override public void visitCriterionExpressionType(ArazzoCriterionExpressionType node) { visited.add("CriterionExpressionType"); }
            @Override public void visitSuccessAction(ArazzoSuccessAction node) { visited.add("SuccessAction"); }
            @Override public void visitFailureAction(ArazzoFailureAction node) { visited.add("FailureAction"); }
            @Override public void visitComponents(Components node) { visited.add("Components"); }
            @Override public void visitSchema(Schema node) { visited.add("Schema"); }
        }, TraverserDirection.down);

        Assertions.assertTrue(visited.contains("Document"));
        Assertions.assertTrue(visited.contains("Info"));
        Assertions.assertTrue(visited.contains("SourceDescription"));
        Assertions.assertTrue(visited.contains("Workflow"));
        Assertions.assertTrue(visited.contains("Step"));
        Assertions.assertTrue(visited.contains("Parameter"));
        Assertions.assertTrue(visited.contains("Reusable"));
        Assertions.assertTrue(visited.contains("RequestBody"));
        Assertions.assertTrue(visited.contains("PayloadReplacement"));
        Assertions.assertTrue(visited.contains("Criterion"));
        Assertions.assertTrue(visited.contains("CriterionExpressionType"));
        Assertions.assertTrue(visited.contains("SuccessAction"));
        Assertions.assertTrue(visited.contains("FailureAction"));
        Assertions.assertTrue(visited.contains("Components"));
        Assertions.assertTrue(visited.contains("Schema"));
    }

    @Test
    public void testTraversalVisitsAllArazzo11Nodes() {
        Document doc = Library.readDocumentFromJSONString(SAMPLE_ARAZZO_11);
        List<String> visited = new ArrayList<>();
        Library.visitTree(doc, new CombinedVisitorAdapter() {
            @Override public void visitDocument(Document node) { visited.add("Document"); }
            @Override public void visitSelector(ArazzoSelector node) { visited.add("Selector"); }
            @Override public void visitExpressionType(ArazzoExpressionType node) { visited.add("ExpressionType"); }
        }, TraverserDirection.down);

        Assertions.assertEquals(List.of("Document", "Selector", "ExpressionType"), visited);
    }

    @Test
    public void testComponentsAndSchemaReferenceResolution() {
        Arazzo10Document doc = (Arazzo10Document) Library.readDocumentFromJSONString(SAMPLE_ARAZZO_10);
        ArazzoWorkflow wf = doc.getWorkflows().get(0);
        ArazzoStep step = wf.getSteps().get(0);

        // JSON Schema $ref in inputs resolves to components.inputs.orderInput
        Node resolvedInput = ReferenceUtil.resolveNodeRef(wf.getInputs());
        Assertions.assertSame(doc.getComponents().getInputs().get("orderInput"), resolvedInput);

        // $components.parameters.<dotted-key> resolves to components.parameters["my.org.page"]
        ArazzoReusable paramReusable = step.getParameters().get(1).asReusable();
        Node resolvedParam = ReferenceUtil.resolveRef(paramReusable.getReference(), paramReusable);
        Assertions.assertInstanceOf(ArazzoParameter.class, resolvedParam);
        Assertions.assertSame(doc.getComponents().getParameters().get("my.org.page"), resolvedParam);

        // $components.successActions.done and $components.failureActions.retry resolve
        ArazzoReusable successReusable = step.getOnSuccess().get(0).asReusable();
        Assertions.assertSame(doc.getComponents().getSuccessActions().get("done"),
                ReferenceUtil.resolveRef(successReusable.getReference(), successReusable));

        ArazzoReusable failureReusable = step.getOnFailure().get(0).asReusable();
        Assertions.assertSame(doc.getComponents().getFailureActions().get("retry"),
                ReferenceUtil.resolveRef(failureReusable.getReference(), failureReusable));

        // Non-existent component returns null
        Assertions.assertNull(ReferenceUtil.resolveRef("$components.parameters.doesNotExist", step));
        Assertions.assertNull(ReferenceUtil.resolveRef("$components.unknown.foo", step));
    }

    @Test
    public void testNodePathsCreateAndResolve() {
        Arazzo11Document doc = (Arazzo11Document) Library.readDocumentFromJSONString(SAMPLE_ARAZZO_11);
        Arazzo11Step step = (Arazzo11Step) doc.getWorkflows().get(0).getSteps().get(0);
        ArazzoSelector selector = step.getOutputs().get("orderId").asSelector();
        ArazzoExpressionType exprType = selector.getType().asExpressionType();

        NodePath selectorPath = Library.createNodePath(selector);
        Assertions.assertEquals("/workflows[0]/steps[0]/outputs[orderId]", selectorPath.toString());
        Assertions.assertSame(selector, Library.resolveNodePath(Library.parseNodePath(selectorPath.toString()), doc));

        NodePath exprPath = Library.createNodePath(exprType);
        Assertions.assertEquals("/workflows[0]/steps[0]/outputs[orderId]/type", exprPath.toString());
        Assertions.assertSame(exprType, Library.resolveNodePath(Library.parseNodePath(exprPath.toString()), doc));
    }

}
