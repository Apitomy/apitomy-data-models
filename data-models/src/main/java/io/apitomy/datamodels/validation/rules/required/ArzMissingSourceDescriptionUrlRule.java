package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Source Description has the required 'url' property.
 */
public class ArzMissingSourceDescriptionUrlRule extends RequiredPropertyValidationRule {

    public ArzMissingSourceDescriptionUrlRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSourceDescription(ArazzoSourceDescription node) {
        this.requireProperty(node, "url", map());
    }

}
