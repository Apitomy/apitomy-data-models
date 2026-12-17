package io.apitomy.datamodels.validation.rules.invalid.format;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Document;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that the Arazzo 1.1 '$self' property is a valid URI-reference without a fragment identifier.
 */
public class ArzInvalidSelfUriRule extends ValidationRule {

    private static final String SELF_URI_REGEX = "^[^\\s<>\"{}\\|\\\\^`#]+$";

    public ArzInvalidSelfUriRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11Document doc = (Arazzo11Document) node;
            String selfUri = doc.get$self();
            if (hasValue(selfUri)) {
                boolean isValid = !selfUri.isEmpty() && RegexUtil.matches(selfUri, SELF_URI_REGEX);
                if (isValid) {
                    String lower = selfUri.toLowerCase();
                    if (lower.startsWith("http://") || lower.startsWith("https://") || lower.startsWith("ftp://")) {
                        isValid = isValidUrl(selfUri);
                    }
                }
                this.reportIfInvalid(isValid, node, "$self", map("self", selfUri));
            }
        }
    }

}
