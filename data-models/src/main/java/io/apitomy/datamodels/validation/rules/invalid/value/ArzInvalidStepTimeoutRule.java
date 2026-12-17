package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Step;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo 1.1 Step 'timeout' is a positive integer.
 */
public class ArzInvalidStepTimeoutRule extends ValidationRule {

    public ArzInvalidStepTimeoutRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11Step step11 = (Arazzo11Step) node;
            Integer timeout = step11.getTimeout();
            if (hasValue(timeout)) {
                boolean isValid = timeout.intValue() > 0;
                this.reportIfInvalid(isValid, node, "timeout", map("timeout", String.valueOf(timeout)));
            }
        }
    }

}
