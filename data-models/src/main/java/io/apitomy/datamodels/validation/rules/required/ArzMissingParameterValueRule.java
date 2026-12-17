package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.Parameter;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Parameter has the required 'value' property.
 */
public class ArzMissingParameterValueRule extends RequiredPropertyValidationRule {

    public ArzMissingParameterValueRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitParameter(Parameter node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            this.requireProperty(node, "value", map());
        }
    }

}
