package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Failure Action 'type' is one of 'end', 'retry', or 'goto'.
 */
public class ArzInvalidFailureActionTypeRule extends ValidationRule {

    public ArzInvalidFailureActionTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitFailureAction(ArazzoFailureAction node) {
        String actionType = node.getType();
        if (hasValue(actionType)) {
            boolean isValid = isValidEnumItem(actionType, array("end", "retry", "goto"));
            this.reportIfInvalid(isValid, node, "type", map("type", actionType));
        }
    }

}
