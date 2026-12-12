package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoCriterionExpressionType;
import io.apitomy.datamodels.models.arazzo.ArazzoExpressionType;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo CriterionExpressionType (1.0) or ExpressionType (1.1)
 * has the required 'type' property.
 */
public class ArzMissingExpressionTypeTypeRule extends RequiredPropertyValidationRule {

    public ArzMissingExpressionTypeTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitCriterionExpressionType(ArazzoCriterionExpressionType node) {
        this.requireProperty(node, "type", map());
    }

    @Override
    public void visitExpressionType(ArazzoExpressionType node) {
        this.requireProperty(node, "type", map());
    }

}
