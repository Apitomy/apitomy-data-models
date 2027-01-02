package io.apitomy.datamodels.validation.rules.invalid.value;

import io.apitomy.datamodels.models.Parameter;
import io.apitomy.datamodels.models.arazzo.ArazzoParameter;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that an Arazzo Parameter 'in' property is an allowed location value.
 */
public class ArzInvalidParameterInRule extends ValidationRule {

    public ArzInvalidParameterInRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitParameter(Parameter node) {
        if (ModelTypeUtil.isArazzoModel(node)) {
            ArazzoParameter param = (ArazzoParameter) node;
            String location = param.getIn();
            if (hasValue(location)) {
                if (ModelTypeUtil.isArazzo11Model(node)) {
                    boolean isValid = isValidEnumItem(location, array("path", "query", "querystring", "header", "cookie", "channel"));
                    this.reportIfInvalid(isValid, node, "in", map("location", location, "options", "path, query, querystring, header, cookie, channel"));
                } else {
                    boolean isValid = isValidEnumItem(location, array("path", "query", "header", "cookie"));
                    this.reportIfInvalid(isValid, node, "in", map("location", location, "options", "path, query, header, cookie"));
                }
            }
        }
    }

}
