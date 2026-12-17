package io.apitomy.datamodels.deref;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.Parameter;
import io.apitomy.datamodels.models.Schema;
import io.apitomy.datamodels.models.arazzo.ArazzoComponents;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.models.arazzo.ArazzoParameter;
import io.apitomy.datamodels.models.arazzo.ArazzoSchema;
import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;

/**
 * Imports an external Node into an Arazzo document. Used during dereferencing to internalize
 * an external reference into the document's {@code components} section ({@code inputs},
 * {@code parameters}, {@code successActions}, or {@code failureActions}).
 */
public class ArazzoNodeImporter extends ReferencedNodeImporter {

    public ArazzoNodeImporter(Document doc, Node nodeWithUnresolvedRef, String reference, boolean shouldInline) {
        super(doc, nodeWithUnresolvedRef, reference, shouldInline);
    }

    @Override
    protected void setPathToImportedNode(Node importedNode, String type, String name) {
        setPathToImportedNode(importedNode, "#/components/" + type + "/" + name);
    }

    @Override
    public void visitSchema(Schema node) {
        String componentType = "inputs";
        if (shouldInline()) {
            inlineComponent(componentType, node);
        } else {
            ArazzoComponents components = ensureArazzoComponents();
            String name = generateNodeName(getNameHintFromRef("ImportedInput"), getComponentNames(components.getInputs()));
            components.addInput(name, (ArazzoSchema) node);
            setPathToImportedNode(node, componentType, name);
        }
    }

    @Override
    public void visitParameter(Parameter node) {
        String componentType = "parameters";
        if (shouldInline()) {
            inlineComponent(componentType, node);
        } else {
            ArazzoComponents components = ensureArazzoComponents();
            String name = generateNodeName(getNameHintFromRef("ImportedParameter"), getComponentNames(components.getParameters()));
            components.addParameter(name, (ArazzoParameter) node);
            setPathToImportedNode(node, componentType, name);
        }
    }

    @Override
    public void visitSuccessAction(ArazzoSuccessAction node) {
        String componentType = "successActions";
        if (shouldInline()) {
            inlineComponent(componentType, node);
        } else {
            ArazzoComponents components = ensureArazzoComponents();
            String name = generateNodeName(getNameHintFromRef("ImportedSuccessAction"), getComponentNames(components.getSuccessActions()));
            components.addSuccessAction(name, node);
            setPathToImportedNode(node, componentType, name);
        }
    }

    @Override
    public void visitFailureAction(ArazzoFailureAction node) {
        String componentType = "failureActions";
        if (shouldInline()) {
            inlineComponent(componentType, node);
        } else {
            ArazzoComponents components = ensureArazzoComponents();
            String name = generateNodeName(getNameHintFromRef("ImportedFailureAction"), getComponentNames(components.getFailureActions()));
            components.addFailureAction(name, node);
            setPathToImportedNode(node, componentType, name);
        }
    }

    private ArazzoComponents ensureArazzoComponents() {
        ArazzoDocument doc = (ArazzoDocument) getDoc();
        if (doc.getComponents() == null) {
            doc.setComponents(doc.createComponents());
        }
        return doc.getComponents();
    }

}
