package io.apitomy.datamodels.validation.rules.mutex;

import io.apitomy.datamodels.models.arazzo.ArazzoStep;
import io.apitomy.datamodels.models.arazzo.v1x.v11.Arazzo11Step;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Step specifies exactly one target:
 * {@code operationId}, {@code operationPath}, {@code workflowId}, or (in 1.1) {@code channelPath}.
 */
public class ArzStepTargetMutualExclusivityRule extends ValidationRule {

    public ArzStepTargetMutualExclusivityRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitStep(ArazzoStep node) {
        int count = 0;
        if (hasValue(node.getOperationId())) {
            count++;
        }
        if (hasValue(node.getOperationPath())) {
            count++;
        }
        if (hasValue(node.getWorkflowId())) {
            count++;
        }
        String allowedTargets = "operationId, operationPath, workflowId";
        if (ModelTypeUtil.isArazzo11Model(node)) {
            Arazzo11Step step11 = (Arazzo11Step) node;
            if (hasValue(step11.getChannelPath())) {
                count++;
            }
            allowedTargets = "operationId, operationPath, channelPath, workflowId";
        }
        if (count != 1) {
            this.report(node, null, map("targets", allowedTargets));
        }
    }

}
