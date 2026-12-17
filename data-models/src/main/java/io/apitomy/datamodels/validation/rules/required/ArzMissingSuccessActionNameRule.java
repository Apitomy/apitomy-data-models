package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Success Action has the required 'name' property.
 */
public class ArzMissingSuccessActionNameRule extends RequiredPropertyValidationRule {

    public ArzMissingSuccessActionNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSuccessAction(ArazzoSuccessAction node) {
        this.requireProperty(node, "name", map());
    }

}
