package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Step;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo 1.1 Step 'action' is one of 'send' or 'receive'.
 */
public class ArzInvalidStepActionRule extends ValidationRule {

    public ArzInvalidStepActionRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11Step step11 = (Arazzo11Step) node;
            String action = step11.getAction();
            if (hasValue(action)) {
                boolean isValid = isValidEnumItem(action, array("send", "receive"));
                this.reportIfInvalid(isValid, node, "action", map("action", action));
            }
        }
    }

}
