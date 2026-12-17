package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.arazzo.ArazzoCriterionExpressionType;
import io.apitomy.datamodels.models.arazzo.ArazzoExpressionType;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates the 'type' and 'version' values on Arazzo CriterionExpressionType (1.0)
 * and ExpressionType (1.1) objects.
 */
public class ArzInvalidExpressionTypeValueRule extends ValidationRule {

    public ArzInvalidExpressionTypeValueRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitCriterionExpressionType(ArazzoCriterionExpressionType node) {
        String exprType = node.getType();
        String version = node.getVersion();
        if (hasValue(exprType)) {
            if (!isValidEnumItem(exprType, array("jsonpath", "xpath"))) {
                this.report(node, "type", map("property", "type", "value", exprType, "options", "jsonpath, xpath"));
                return;
            }
            if (hasValue(version)) {
                validateVersion(node, exprType, version, false);
            }
        }
    }

    @Override
    public void visitExpressionType(ArazzoExpressionType node) {
        String exprType = node.getType();
        String version = node.getVersion();
        if (hasValue(exprType)) {
            if (!isValidEnumItem(exprType, array("jsonpath", "xpath", "jsonpointer"))) {
                this.report(node, "type", map("property", "type", "value", exprType, "options", "jsonpath, xpath, jsonpointer"));
                return;
            }
            if (hasValue(version)) {
                validateVersion(node, exprType, version, true);
            }
        }
    }

    private void validateVersion(Node node, String exprType, String version, boolean isV11) {
        if ("jsonpath".equals(exprType)) {
            if (isV11) {
                boolean isValid = isValidEnumItem(version, array("rfc9535", "draft-goessner-dispatch-jsonpath-00"));
                this.reportIfInvalid(isValid, node, "version", map("property", "version", "value", version, "options", "rfc9535, draft-goessner-dispatch-jsonpath-00"));
            } else {
                boolean isValid = isValidEnumItem(version, array("draft-goessner-dispatch-jsonpath-00"));
                this.reportIfInvalid(isValid, node, "version", map("property", "version", "value", version, "options", "draft-goessner-dispatch-jsonpath-00"));
            }
        } else if ("xpath".equals(exprType)) {
            if (isV11) {
                boolean isValid = isValidEnumItem(version, array("xpath-10", "xpath-20", "xpath-30", "xpath-31"));
                this.reportIfInvalid(isValid, node, "version", map("property", "version", "value", version, "options", "xpath-10, xpath-20, xpath-30, xpath-31"));
            } else {
                boolean isValid = isValidEnumItem(version, array("xpath-10", "xpath-20", "xpath-30"));
                this.reportIfInvalid(isValid, node, "version", map("property", "version", "value", version, "options", "xpath-10, xpath-20, xpath-30"));
            }
        } else if ("jsonpointer".equals(exprType)) {
            boolean isValid = isValidEnumItem(version, array("rfc6901"));
            this.reportIfInvalid(isValid, node, "version", map("property", "version", "value", version, "options", "rfc6901"));
        }
    }

}
