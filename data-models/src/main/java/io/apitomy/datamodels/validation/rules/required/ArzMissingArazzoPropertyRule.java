package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo document has the required 'arazzo' version property.
 */
public class ArzMissingArazzoPropertyRule extends RequiredPropertyValidationRule {

    public ArzMissingArazzoPropertyRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        this.requireProperty(node, "arazzo", map());
    }

}
