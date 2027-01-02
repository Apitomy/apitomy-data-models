package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Source Description 'type' is an allowed value.
 */
public class ArzInvalidSourceDescriptionTypeRule extends ValidationRule {

    public ArzInvalidSourceDescriptionTypeRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSourceDescription(ArazzoSourceDescription node) {
        String sourceType = node.getType();
        if (hasValue(sourceType)) {
            if (ModelTypeUtil.isArazzo11Model(node)) {
                boolean isValid = isValidEnumItem(sourceType, array("openapi", "arazzo", "asyncapi"));
                this.reportIfInvalid(isValid, node, "type", map("type", sourceType, "options", "openapi, arazzo, asyncapi"));
            } else {
                boolean isValid = isValidEnumItem(sourceType, array("openapi", "arazzo"));
                this.reportIfInvalid(isValid, node, "type", map("type", sourceType, "options", "openapi, arazzo"));
            }
        }
    }

}
