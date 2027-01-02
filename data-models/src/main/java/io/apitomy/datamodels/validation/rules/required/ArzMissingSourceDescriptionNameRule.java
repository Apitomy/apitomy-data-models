package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Source Description has the required 'name' property.
 */
public class ArzMissingSourceDescriptionNameRule extends RequiredPropertyValidationRule {

    public ArzMissingSourceDescriptionNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSourceDescription(ArazzoSourceDescription node) {
        this.requireProperty(node, "name", map());
    }

}
