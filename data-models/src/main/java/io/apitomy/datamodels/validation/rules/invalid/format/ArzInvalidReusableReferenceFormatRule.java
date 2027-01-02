package io.apitomy.datamodels.validation.rules.invalid.format;

import io.apitomy.datamodels.models.arazzo.ArazzoReusable;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Reusable object's 'reference' is a well-formed runtime expression
 * pointing to a component (e.g. {@code $components.parameters.page}).
 */
public class ArzInvalidReusableReferenceFormatRule extends ValidationRule {

    private static final String REUSABLE_REF_REGEX = "^\\$components\\.(inputs|parameters|successActions|failureActions)\\.[a-zA-Z0-9\\.\\-_]+$";

    public ArzInvalidReusableReferenceFormatRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitReusable(ArazzoReusable node) {
        String expression = node.getReference();
        if (hasValue(expression)) {
            boolean isValid = RegexUtil.matches(expression, REUSABLE_REF_REGEX);
            this.reportIfInvalid(isValid, node, "reference", map("reference", expression));
        }
    }

}
