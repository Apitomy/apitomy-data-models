package io.apitomy.datamodels.validation.rules.invalid.reference;

import io.apitomy.datamodels.models.Referenceable;
import io.apitomy.datamodels.models.Schema;
import io.apitomy.datamodels.refs.ReferenceUtil;
import io.apitomy.datamodels.validation.ValidationRule;
import io.apitomy.datamodels.validation.ValidationRuleMetaData;

/**
 * Validates that JSON Schema '$ref' references inside Arazzo 'inputs' resolve.
 */
public class ArzInvalidSchemaReferenceRule extends ValidationRule {

    public ArzInvalidSchemaReferenceRule(ValidationRuleMetaData ruleInfo) {
        super(ruleInfo);
    }

    @Override
    public void visitSchema(Schema node) {
        String targetRef = ((Referenceable) node).get$ref();
        if (hasValue(targetRef)) {
            this.reportIfInvalid(ReferenceUtil.canResolveRef(targetRef, node), node, "$ref", map());
        }
    }

}
