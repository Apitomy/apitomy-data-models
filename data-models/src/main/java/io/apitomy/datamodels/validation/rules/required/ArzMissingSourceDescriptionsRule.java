package io.apitomy.datamodels.validation.rules.required;

import java.util.List;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo document defines at least one entry in 'sourceDescriptions'.
 */
public class ArzMissingSourceDescriptionsRule extends RequiredPropertyValidationRule {

    public ArzMissingSourceDescriptionsRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoDocument doc = (ArazzoDocument) node;
            List<ArazzoSourceDescription> sources = doc.getSourceDescriptions();
            if (sources == null || sources.isEmpty()) {
                this.report(node, "sourceDescriptions", map());
            }
        }
    }

}
