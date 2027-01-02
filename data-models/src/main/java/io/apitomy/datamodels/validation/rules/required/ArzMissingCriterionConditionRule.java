package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoCriterion;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Criterion has the required 'condition' property.
 */
public class ArzMissingCriterionConditionRule extends RequiredPropertyValidationRule {

    public ArzMissingCriterionConditionRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitCriterion(ArazzoCriterion node) {
        this.requireProperty(node, "condition", map());
    }

}
