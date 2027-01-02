package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoPayloadReplacement;
import io.apitomy.datamodels.models.arazzo.ArazzoSelector;
import io.apitomy.datamodels.models.arazzo.ExpressionTypeStringUnion;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11PayloadReplacement;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that when an Arazzo 1.1 Selector 'type' or PayloadReplacement 'targetSelectorType'
 * is a string, it is one of 'jsonpointer', 'jsonpath', or 'xpath'.
 */
public class ArzInvalidSelectorTypeRule extends ValidationRule {

    public ArzInvalidSelectorTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSelector(ArazzoSelector node) {
        ExpressionTypeStringUnion typeUnion = node.getType();
        if (typeUnion != null && typeUnion.isString()) {
            String typeStr = typeUnion.asString();
            if (hasValue(typeStr)) {
                boolean isValid = isValidEnumItem(typeStr, array("jsonpointer", "jsonpath", "xpath"));
                this.reportIfInvalid(isValid, node, "type", map("type", typeStr));
            }
        }
    }

    @Override
    public void visitPayloadReplacement(ArazzoPayloadReplacement node) {
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11PayloadReplacement pr11 = (Arazzo11PayloadReplacement) node;
            ExpressionTypeStringUnion typeUnion = pr11.getTargetSelectorType();
            if (typeUnion != null && typeUnion.isString()) {
                String typeStr = typeUnion.asString();
                if (hasValue(typeStr)) {
                    boolean isValid = isValidEnumItem(typeStr, array("jsonpointer", "jsonpath", "xpath"));
                    this.reportIfInvalid(isValid, node, "targetSelectorType", map("type", typeStr));
                }
            }
        }
    }

}
