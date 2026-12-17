package io.apitomy.datamodels.validation.rules.invalid.name;

import java.util.Map;

import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.ArazzoWorkflow;
import io.apitomy.datamodels.util.NodeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that all keys in Arazzo Workflow and Step {@code outputs} maps match
 * {@code ^[a-zA-Z0-9\.\-_]+$}.
 */
public class ArzInvalidOutputKeyNameRule extends OasInvalidPropertyNameRule {

    public ArzInvalidOutputKeyNameRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitWorkflow(ArazzoWorkflow node) {
        validateOutputs(node);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        validateOutputs(node);
    }

    @SuppressWarnings("unchecked")
    private void validateOutputs(Node node) {
        Map<String, ?> outputs = (Map<String, ?>) NodeUtil.getProperty(node, "outputs");
        if (outputs != null) {
            for (String key : outputs.keySet()) {
                if (!isValidDefinitionName(key)) {
                    this.report(node, "outputs[" + key + "]", map("key", key));
                }
            }
        }
    }

}
