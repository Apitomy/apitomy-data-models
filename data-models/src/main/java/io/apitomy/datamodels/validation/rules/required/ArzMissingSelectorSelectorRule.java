package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSelector;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo 1.1 Selector has the required 'selector' property.
 */
public class ArzMissingSelectorSelectorRule extends RequiredPropertyValidationRule {

    public ArzMissingSelectorSelectorRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSelector(ArazzoSelector node) {
        this.requireProperty(node, "selector", map());
    }

}
