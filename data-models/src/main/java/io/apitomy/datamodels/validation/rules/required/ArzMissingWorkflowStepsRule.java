package io.apitomy.datamodels.validation.rules.required;

import java.util.List;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Workflow defines at least one entry in 'steps'.
 */
public class ArzMissingWorkflowStepsRule extends RequiredPropertyValidationRule {

    public ArzMissingWorkflowStepsRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitWorkflow(ArazzoWorkflow node) {
        List<ArazzoStep> steps = node.getSteps();
        if (steps == null || steps.isEmpty()) {
            this.report(node, "steps", map());
        }
    }

}
