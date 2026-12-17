package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Success Action has the required 'type' property.
 */
public class ArzMissingSuccessActionTypeRule extends RequiredPropertyValidationRule {

    public ArzMissingSuccessActionTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSuccessAction(ArazzoSuccessAction node) {
        this.requireProperty(node, "type", map());
    }

}
