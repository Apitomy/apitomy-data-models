package io.apitomy.datamodels.validation.rules.invalid.name;

import java.util.Map;

import io.apitomy.datamodels.models.Components;
import io.apitomy.datamodels.models.arazzo.ArazzoComponents;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that all keys in Arazzo {@code components} maps match {@code ^[a-zA-Z0-9\.\-_]+$}.
 */
public class ArzInvalidComponentKeyNameRule extends OasInvalidPropertyNameRule {

    public ArzInvalidComponentKeyNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitComponents(Components node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoComponents components = (ArazzoComponents) node;
            validateMapKeys(components.getInputs(), node, "inputs");
            validateMapKeys(components.getParameters(), node, "parameters");
            validateMapKeys(components.getSuccessActions(), node, "successActions");
            validateMapKeys(components.getFailureActions(), node, "failureActions");
        }
    }

    private void validateMapKeys(Map<String, ?> map, Components node, String propertyName) {
        if (map != null) {
            for (String key : map.keySet()) {
                if (!isValidDefinitionName(key)) {
                    this.report(node, propertyName + "[" + key + "]", map("key", key));
                }
            }
        }
    }

}
