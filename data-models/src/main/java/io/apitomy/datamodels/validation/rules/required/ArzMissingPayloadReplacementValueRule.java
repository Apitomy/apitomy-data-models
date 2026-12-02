package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoPayloadReplacement;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Payload Replacement has the required 'value' property.
 */
public class ArzMissingPayloadReplacementValueRule extends RequiredPropertyValidationRule {

    public ArzMissingPayloadReplacementValueRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitPayloadReplacement(ArazzoPayloadReplacement node) {
        this.requireProperty(node, "value", map());
    }

}
