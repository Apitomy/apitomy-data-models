package io.apitomy.datamodels.validation.rules.other;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that every Workflow in an Arazzo document has a unique 'workflowId'.
 */
public class ArzDuplicateWorkflowIdRule extends ValidationRule {

    public ArzDuplicateWorkflowIdRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoDocument doc = (ArazzoDocument) node;
            List<ArazzoWorkflow> workflows = doc.getWorkflows();
            if (workflows != null) {
                Set<String> ids = new HashSet<String>();
                for (int i = 0; i < workflows.size(); i++) {
                    ArazzoWorkflow workflow = workflows.get(i);
                    if (hasValue(workflow.getWorkflowId())) {
                        if (!ids.add(workflow.getWorkflowId())) {
                            this.report(workflow, "workflowId", map("workflowId", workflow.getWorkflowId()));
                        }
                    }
                }
            }
        }
    }

}
