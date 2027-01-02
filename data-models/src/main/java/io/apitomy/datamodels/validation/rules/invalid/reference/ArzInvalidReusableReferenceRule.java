package io.apitomy.datamodels.validation.rules.invalid.reference;

import io.apitomy.datamodels.models.arazzo.ArazzoReusable;
import io.apitomy.datamodels.refs.ReferenceUtil;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Reusable object's '$components.*' reference resolves to an
 * existing component within the document.
 */
public class ArzInvalidReusableReferenceRule extends ValidationRule {

    private static final String REUSABLE_REF_REGEX = "^\\$components\\.(inputs|parameters|successActions|failureActions)\\.[a-zA-Z0-9\\.\\-_]+$";

    public ArzInvalidReusableReferenceRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitReusable(ArazzoReusable node) {
        String expression = node.getReference();
        if (hasValue(expression) && RegexUtil.matches(expression, REUSABLE_REF_REGEX)) {
            this.reportIfInvalid(ReferenceUtil.canResolveRef(expression, node), node, "reference", map("reference", expression));
        }
    }

}
