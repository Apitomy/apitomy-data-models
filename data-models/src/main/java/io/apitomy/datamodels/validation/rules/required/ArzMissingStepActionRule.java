package io.apitomy.datamodels.validation.rules.required;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Step;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo 1.1 Step defines 'action' whenever 'channelPath' is set.
 */
public class ArzMissingStepActionRule extends RequiredPropertyValidationRule {

    public ArzMissingStepActionRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11Step step11 = (Arazzo11Step) node;
            if (hasValue(step11.getChannelPath())) {
                this.requireProperty(node, "action", map());
            }
        }
    }

}
