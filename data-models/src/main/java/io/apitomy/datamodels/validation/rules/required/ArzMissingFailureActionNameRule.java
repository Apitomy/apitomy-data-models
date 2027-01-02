package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Failure Action has the required 'name' property.
 */
public class ArzMissingFailureActionNameRule extends RequiredPropertyValidationRule {

    public ArzMissingFailureActionNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitFailureAction(ArazzoFailureAction node) {
        this.requireProperty(node, "name", map());
    }

}
