package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Workflow has the required 'workflowId' property.
 */
public class ArzMissingWorkflowIdRule extends RequiredPropertyValidationRule {

    public ArzMissingWorkflowIdRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitWorkflow(ArazzoWorkflow node) {
        this.requireProperty(node, "workflowId", map());
    }

}
