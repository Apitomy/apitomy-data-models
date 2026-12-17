package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoCriterion;
import io.apitomy.datamodels.util.NodeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Criterion defines 'context' whenever 'type' is specified.
 */
public class ArzMissingCriterionContextRule extends RequiredPropertyValidationRule {

    public ArzMissingCriterionContextRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitCriterion(ArazzoCriterion node) {
        Object criterionType = NodeUtil.getProperty(node, "type");
        if (hasValue(criterionType)) {
            this.requireProperty(node, "context", map());
        }
    }

}
