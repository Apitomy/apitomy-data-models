package io.apitomy.datamodels.validation.rules.other;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.apitomy.datamodels.models.Document;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.models.arazzo.ArazzoSourceDescription;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that every Source Description in an Arazzo document has a unique 'name'.
 */
public class ArzDuplicateSourceDescriptionNameRule extends ValidationRule {

    public ArzDuplicateSourceDescriptionNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitDocument(Document node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoDocument doc = (ArazzoDocument) node;
            List<ArazzoSourceDescription> sources = doc.getSourceDescriptions();
            if (sources != null) {
                Set<String> names = new HashSet<String>();
                for (int i = 0; i < sources.size(); i++) {
                    ArazzoSourceDescription source = sources.get(i);
                    if (hasValue(source.getName())) {
                        if (!names.add(source.getName())) {
                            this.report(source, "name", map("name", source.getName()));
                        }
                    }
                }
            }
        }
    }

}
