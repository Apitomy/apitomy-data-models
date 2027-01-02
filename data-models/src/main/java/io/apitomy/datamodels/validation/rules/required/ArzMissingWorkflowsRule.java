package io.apitomy.datamodels.validation.rules.required;

import java.util.List;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo document defines at least one entry in 'workflows'.
 */
public class ArzMissingWorkflowsRule extends RequiredPropertyValidationRule {

    public ArzMissingWorkflowsRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoDocument doc = (ArazzoDocument) node;
            List<ArazzoWorkflow> workflows = doc.getWorkflows();
            if (workflows == null || workflows.isEmpty()) {
                this.report(node, "workflows", map());
            }
        }
    }

}
