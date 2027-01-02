package io.apitomy.datamodels.validation.rules.invalid.format;

import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Source Description 'url' is a valid URI-reference (absolute URL
 * or relative URI-reference per RFC 3986).
 */
public class ArzInvalidSourceDescriptionUrlRule extends ValidationRule {

    private static final String URI_REF_REGEX = "^[^\\s<>\"{}\\|\\\\^`]+$";

    public ArzInvalidSourceDescriptionUrlRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSourceDescription(ArazzoSourceDescription node) {
        String url = node.getUrl();
        if (hasValue(url)) {
            boolean isValid = isValidUriReference(url);
            this.reportIfInvalid(isValid, node, "url", map("url", url));
        }
    }

    private boolean isValidUriReference(String value) {
        if (value.isEmpty() || !RegexUtil.matches(value, URI_REF_REGEX)) {
            return false;
        }
        String lower = value.toLowerCase();
        if (lower.startsWith("http://") || lower.startsWith("https://") || lower.startsWith("ftp://")) {
            return isValidUrl(value);
        }
        if (value.indexOf("://") != -1) {
            return RegexUtil.matches(value, "^[a-zA-Z][a-zA-Z0-9+.-]*://[^\\s]+$");
        }
        return true;
    }

}
