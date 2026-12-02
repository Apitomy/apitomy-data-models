package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that Arazzo Failure Action 'retryAfter' and 'retryLimit' properties are only
 * used when 'type' is 'retry' and have non-negative values.
 */
public class ArzInvalidFailureActionRetryPropertiesRule extends ValidationRule {

    public ArzInvalidFailureActionRetryPropertiesRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitFailureAction(ArazzoFailureAction node) {
        String actionType = node.getType();
        Number retryAfter = node.getRetryAfter();
        Integer retryLimit = node.getRetryLimit();

        if (hasValue(retryAfter)) {
            if (hasValue(actionType) && !"retry".equals(actionType)) {
                this.report(node, "retryAfter", map("property", "retryAfter", "reason", "only applicable when type is 'retry'"));
            } else if (retryAfter.doubleValue() < 0) {
                this.report(node, "retryAfter", map("property", "retryAfter", "reason", "must be a non-negative number"));
            }
        }

        if (hasValue(retryLimit)) {
            if (hasValue(actionType) && !"retry".equals(actionType)) {
                this.report(node, "retryLimit", map("property", "retryLimit", "reason", "only applicable when type is 'retry'"));
            } else if (retryLimit.intValue() < 0) {
                this.report(node, "retryLimit", map("property", "retryLimit", "reason", "must be a non-negative integer"));
            }
        }
    }

}
