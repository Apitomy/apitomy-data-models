package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Step has the required 'stepId' property.
 */
public class ArzMissingStepIdRule extends RequiredPropertyValidationRule {

    public ArzMissingStepIdRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        this.requireProperty(node, "stepId", map());
    }

}
