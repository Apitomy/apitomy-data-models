package io.apitomy.datamodels.validation.rules.mutex;

import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.arazzo.ArazzoFailureAction;
import io.apitomy.datamodels.models.arazzo.ArazzoSuccessAction;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that Arazzo Success Action and Failure Action objects set at most one of
 * {@code workflowId} or {@code stepId}, and that actions with {@code type: "goto"} specify
 * one of them.
 */
public class ArzActionTargetMutualExclusivityRule extends ValidationRule {

    public ArzActionTargetMutualExclusivityRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSuccessAction(ArazzoSuccessAction node) {
        validateTarget(node, node.getType(), node.getWorkflowId(), node.getStepId());
    }

    @Override
    public void visitFailureAction(ArazzoFailureAction node) {
        validateTarget(node, node.getType(), node.getWorkflowId(), node.getStepId());
    }

    private void validateTarget(Node node, String actionType, String workflowId, String stepId) {
        boolean hasWorkflow = hasValue(workflowId);
        boolean hasStep = hasValue(stepId);
        if (hasWorkflow && hasStep) {
            this.report(node, null, map("reason", "'workflowId' and 'stepId' are mutually exclusive"));
        } else if ("goto".equals(actionType) && !hasWorkflow && !hasStep) {
            this.report(node, null, map("reason", "actions of type 'goto' must specify either 'workflowId' or 'stepId'"));
        }
    }

}
