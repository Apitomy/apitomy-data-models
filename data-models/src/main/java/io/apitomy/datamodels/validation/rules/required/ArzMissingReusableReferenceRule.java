package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoReusable;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Reusable object has the required 'reference' property.
 */
public class ArzMissingReusableReferenceRule extends RequiredPropertyValidationRule {

    public ArzMissingReusableReferenceRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitReusable(ArazzoReusable node) {
        this.requireProperty(node, "reference", map());
    }

}
