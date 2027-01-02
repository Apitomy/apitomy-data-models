package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoCriterion;
import io.apitomy.datamodels.models.arazzo.CriterionExpressionTypeStringUnion;
import io.apitomy.datamodels.models.arazzo.ExpressionTypeStringUnion;
import io.apitomy.datamodels.models.arazzo.v1x.v10.Arazzo10Criterion;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Criterion;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that when an Arazzo Criterion 'type' is a string, it is one of
 * 'simple', 'regex', 'jsonpath', or 'xpath'.
 */
public class ArzInvalidCriterionTypeRule extends ValidationRule {

    public ArzInvalidCriterionTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitCriterion(ArazzoCriterion node) {
        String typeStr = null;
        if (ModelTypeUtil.isArazzo10Model(node)) {
            CriterionExpressionTypeStringUnion typeUnion = ((Arazzo10Criterion) node).getType();
            if (typeUnion != null && typeUnion.isString()) {
                typeStr = typeUnion.asString();
            }
        } else if (ModelTypeUtil.isArazzo11Model(node)) {
            ExpressionTypeStringUnion typeUnion = ((Arazzo11Criterion) node).getType();
            if (typeUnion != null && typeUnion.isString()) {
                typeStr = typeUnion.asString();
            }
        }
        if (hasValue(typeStr)) {
            boolean isValid = isValidEnumItem(typeStr, array("simple", "regex", "jsonpath", "xpath"));
            this.reportIfInvalid(isValid, node, "type", map("type", typeStr));
        }
    }

}
