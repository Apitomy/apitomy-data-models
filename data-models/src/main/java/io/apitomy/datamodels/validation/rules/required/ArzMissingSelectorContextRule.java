package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSelector;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo 1.1 Selector has the required 'context' property.
 */
public class ArzMissingSelectorContextRule extends RequiredPropertyValidationRule {

    public ArzMissingSelectorContextRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSelector(ArazzoSelector node) {
        this.requireProperty(node, "context", map());
    }

}
