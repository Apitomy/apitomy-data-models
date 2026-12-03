package io.apitomy.datamodels;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.apitomy.datamodels.models.ModelType;

import io.apitomy.datamodels.models.util.JsonUtil;

public class ModelTypeDetector {

    private static String getStringProp(ObjectNode json, String name) {
        JsonNode node = JsonUtil.getProperty(json, name);
        if (JsonUtil.isString(node)) {
            return JsonUtil.toString(node);
        }
        return null;
    }

    /**
     * Called to discover what type of model the given JSON data represents.  This method
     * interrogates the following appropriate top level properties:
     *
     * - asyncapi
     * - openapi
     * - swagger
     * - openrpc
     * - arazzo
     *
     * Based on which property is defined, and the value of that property, the correct model
     * type is determined and returned.
     *
     * @param json
     */
    public static ModelType discoverModelType(ObjectNode json) {
        String asyncapi = getStringProp(json, "asyncapi");
        String openapi = getStringProp(json, "openapi");
        String swagger = getStringProp(json, "swagger");
        if (asyncapi != null) {
            if (asyncapi.startsWith("2.0")) {
                return ModelType.ASYNCAPI20;
            } else if (asyncapi.startsWith("2.1")) {
                return ModelType.ASYNCAPI21;
            } else if (asyncapi.startsWith("2.2")) {
                return ModelType.ASYNCAPI22;
            } else if (asyncapi.startsWith("2.3")) {
                return ModelType.ASYNCAPI23;
            } else if (asyncapi.startsWith("2.4")) {
                return ModelType.ASYNCAPI24;
            } else if (asyncapi.startsWith("2.5")) {
                return ModelType.ASYNCAPI25;
            } else if (asyncapi.startsWith("2.6")) {
                return ModelType.ASYNCAPI26;
            } else if (asyncapi.startsWith("3.0")) {
                return ModelType.ASYNCAPI30;
            } else if (asyncapi.startsWith("3.1")) {
                return ModelType.ASYNCAPI31;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported AsyncAPI version: " + asyncapi);
            }
        }
        if (openapi != null) {
            if (openapi.startsWith("2.")) {
                return ModelType.OPENAPI20;
            } else if (openapi.startsWith("3.0")) {
                return ModelType.OPENAPI30;
            } else if (openapi.startsWith("3.1")) {
                return ModelType.OPENAPI31;
            } else if (openapi.startsWith("3.2")) {
                return ModelType.OPENAPI32;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported OpenAPI version: " + openapi);
            }
        }
        if (swagger != null) {
            if (swagger.startsWith("2.")) {
                return ModelType.OPENAPI20;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported OpenAPI/Swagger version: " + swagger);
            }
        }

        String openrpc = getStringProp(json, "openrpc");
        if (openrpc != null) {
            if (openrpc.startsWith("1.3")) {
                return ModelType.OPENRPC13;
            } else if (openrpc.startsWith("1.4")) {
                return ModelType.OPENRPC14;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported OpenRPC version: " + openrpc);
            }
        }

        String arazzo = getStringProp(json, "arazzo");
        if (arazzo != null) {
            if (arazzo.startsWith("1.0.") || "1.0".equals(arazzo)) {
                return ModelType.ARAZZO10;
            } else if (arazzo.startsWith("1.1.") || "1.1".equals(arazzo)) {
                return ModelType.ARAZZO11;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported Arazzo version: " + arazzo);
            }
        }

        String schema = getStringProp(json, "$schema");
        if (schema != null) {
            if (schema.contains("draft-04")) {
                return ModelType.JD4;
            } else if (schema.contains("draft-06")) {
                return ModelType.JD6;
            } else if (schema.contains("draft-07")) {
                return ModelType.JD7;
            } else if (schema.contains("2019-09")) {
                return ModelType.JM201909;
            } else if (schema.contains("2020-12")) {
                return ModelType.JM202012;
            } else {
                throw new UnsupportedModelTypeException("Unknown/unsupported JSON Schema version: " + schema);
            }
        }

        // TODO: Implement smarter JSON Schema detection and version inference.
        //  Should check for schema keywords (type, properties, allOf, etc.) and
        //  version-specific keywords ($defs → 2019-09+, prefixItems → 2020-12, etc.)
        //  before falling back. Currently defaults to Draft 7 for any unrecognized document.
        return ModelType.JD7;
    }
}
