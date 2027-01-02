package io.apitomy.datamodels.validation.rules.invalid.name;

import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Source Description 'name' conforms to the recommended
 * pattern {@code ^[A-Za-z0-9_\-]+$} (SHOULD in the Arazzo specification).
 */
public class ArzInvalidSourceDescriptionNameRule extends ValidationRule {

    private static final String SOURCE_NAME_REGEX = "^[A-Za-z0-9_\\-]+$";

    public ArzInvalidSourceDescriptionNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSourceDescription(ArazzoSourceDescription node) {
        String name = node.getName();
        if (hasValue(name)) {
            boolean isValid = RegexUtil.matches(name, SOURCE_NAME_REGEX);
            this.reportIfInvalid(isValid, node, "name", map("name", name));
        }
    }

}
