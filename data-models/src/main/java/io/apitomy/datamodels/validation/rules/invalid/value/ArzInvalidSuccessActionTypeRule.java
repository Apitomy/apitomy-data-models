package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Success Action 'type' is one of 'end' or 'goto'.
 */
public class ArzInvalidSuccessActionTypeRule extends ValidationRule {

    public ArzInvalidSuccessActionTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSuccessAction(ArazzoSuccessAction node) {
        String actionType = node.getType();
        if (hasValue(actionType)) {
            boolean isValid = isValidEnumItem(actionType, array("end", "goto"));
            this.reportIfInvalid(isValid, node, "type", map("type", actionType));
        }
    }

}
