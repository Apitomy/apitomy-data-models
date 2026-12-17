package io.apitomy.datamodels.validation.rules.other;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that every Step within an Arazzo Workflow has a unique 'stepId'.
 */
public class ArzDuplicateStepIdRule extends ValidationRule {

    public ArzDuplicateStepIdRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitWorkflow(ArazzoWorkflow node) {
        List<ArazzoStep> steps = node.getSteps();
        if (steps != null) {
            Set<String> ids = new HashSet<String>();
            for (int i = 0; i < steps.size(); i++) {
                ArazzoStep step = steps.get(i);
                if (hasValue(step.getStepId())) {
                    if (!ids.add(step.getStepId())) {
                        this.report(step, "stepId", map("stepId", step.getStepId()));
                    }
                }
            }
        }
    }

}
