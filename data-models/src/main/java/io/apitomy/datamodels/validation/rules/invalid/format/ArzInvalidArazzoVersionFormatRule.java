package io.apitomy.datamodels.validation.rules.invalid.format;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.util.RegexUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that the Arazzo version property matches the expected major.minor.patch pattern.
 */
public class ArzInvalidArazzoVersionFormatRule extends ValidationRule {

    public ArzInvalidArazzoVersionFormatRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoDocument doc = (ArazzoDocument) node;
            if (hasValue(doc.getArazzo())) {
                String version = doc.getArazzo();
                boolean isValid = false;
                if (ModelTypeUtil.isArazzo10Model(node)) {
                    isValid = RegexUtil.matches(version, "^1\\.0\\.\\d+(-.+)?$");
                } else if (ModelTypeUtil.isArazzo11Model(node)) {
                    isValid = RegexUtil.matches(version, "^1\\.1\\.\\d+(-.+)?$");
                }
                this.reportIfInvalid(isValid, node, "arazzo", map("version", version));
            }
        }
    }

}
