package io.apitomy.datamodels.util;

import io.apitomy.datamodels.UnsupportedModelTypeException;
import io.apitomy.datamodels.models.ModelType;
import io.apitomy.datamodels.models.Node;

public class ModelTypeUtil {

    public static ModelType fromString(String type) {
        return ModelType.valueOf(type);
    }

    public static String getVersion(ModelType type) {
        switch (type) {
            case ARAZZO10:
                return "1.0.1";
            case ARAZZO11:
                return "1.1.0";
            case ASYNCAPI20:
                return "2.0.0";
            case ASYNCAPI21:
                return "2.1.0";
            case ASYNCAPI22:
                return "2.2.0";
            case ASYNCAPI23:
                return "2.3.0";
            case ASYNCAPI24:
                return "2.4.0";
            case ASYNCAPI25:
                return "2.5.0";
            case ASYNCAPI26:
                return "2.6.0";
            case ASYNCAPI30:
                return "3.0.0";
            case ASYNCAPI31:
                return "3.1.0";
            case JD4:
                return "http://json-schema.org/draft-04/schema#";
            case JD6:
                return "http://json-schema.org/draft-06/schema#";
            case JD7:
                return "http://json-schema.org/draft-07/schema#";
            case JM201909:
                return "https://json-schema.org/draft/2019-09/schema";
            case JM202012:
                return "https://json-schema.org/draft/2020-12/schema";
            case OPENAPI20:
                return "2.0";
            case OPENAPI30:
                return "3.0.3";
            case OPENAPI31:
                return "3.1.0";
            case OPENAPI32:
                return "3.2.0";
            case OPENRPC13:
                return "1.3.2";
            case OPENRPC14:
                return "1.4.0";
        }
        throw new UnsupportedModelTypeException("Unsupported model type: " + type.name());
    }

    /**
     * Returns the JSON property name used to store the specification version
     * for the given model type (e.g. "openapi", "asyncapi", "swagger", "openrpc").
     * @param type the model type
     * @return the version property name
     */
    public static String getVersionPropertyName(ModelType type) {
        switch (type) {
            case OPENAPI20:
                return "swagger";
            case OPENAPI30:
            case OPENAPI31:
            case OPENAPI32:
                return "openapi";
            case ASYNCAPI20:
            case ASYNCAPI21:
            case ASYNCAPI22:
            case ASYNCAPI23:
            case ASYNCAPI24:
            case ASYNCAPI25:
            case ASYNCAPI26:
            case ASYNCAPI30:
            case ASYNCAPI31:
                return "asyncapi";
            case OPENRPC13:
            case OPENRPC14:
                return "openrpc";
            case ARAZZO10:
            case ARAZZO11:
                return "arazzo";
            case JD4:
            case JD6:
            case JD7:
            case JM201909:
            case JM202012:
                return "$schema";
        }
        throw new UnsupportedModelTypeException("Unsupported model type: " + type.name());
    }

    public static boolean isOpenApiModel(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI20:
            case OPENAPI30:
            case OPENAPI31:
            case OPENAPI32:
                return true;
            default:
                return false;
        }
    }

    public static boolean isAsyncApiModel(Node node) {
        switch (node.root().modelType()) {
            case ASYNCAPI20:
            case ASYNCAPI21:
            case ASYNCAPI22:
            case ASYNCAPI23:
            case ASYNCAPI24:
            case ASYNCAPI25:
            case ASYNCAPI26:
            case ASYNCAPI30:
            case ASYNCAPI31:
                return true;
            default:
                return false;
        }
    }

    public static boolean isAsyncApi2Model(Node node) {
        switch (node.root().modelType()) {
            case ASYNCAPI20:
            case ASYNCAPI21:
            case ASYNCAPI22:
            case ASYNCAPI23:
            case ASYNCAPI24:
            case ASYNCAPI25:
            case ASYNCAPI26:
                return true;
            default:
                return false;
        }
    }

    public static boolean isAsyncApi3Model(Node node) {
        switch (node.root().modelType()) {
            case ASYNCAPI30:
            case ASYNCAPI31:
                return true;
            default:
                return false;
        }
    }

    public static boolean isAsyncApi30Model(Node node) {
        switch (node.root().modelType()) {
            case ASYNCAPI30:
                return true;
            default:
                return false;
        }
    }

    public static boolean isAsyncApi31Model(Node node) {
        switch (node.root().modelType()) {
            case ASYNCAPI31:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenApi3Model(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI30:
            case OPENAPI31:
            case OPENAPI32:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenApi2Model(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI20:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenApi30Model(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI30:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenApi31Model(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI31:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenApi32Model(Node node) {
        switch (node.root().modelType()) {
            case OPENAPI32:
                return true;
            default:
                return false;
        }
    }

    public static boolean isJsonSchemaModel(Node node) {
        switch (node.root().modelType()) {
            case JD4:
            case JD6:
            case JD7:
            case JM201909:
            case JM202012:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOpenRpcModel(Node node) {
        switch (node.root().modelType()) {
            case OPENRPC13:
            case OPENRPC14:
                return true;
            default:
                return false;
        }
    }

    public static boolean isArazzoModel(Node node) {
        switch (node.root().modelType()) {
            case ARAZZO10:
            case ARAZZO11:
                return true;
            default:
                return false;
        }
    }

    public static boolean isArazzo10Model(Node node) {
        switch (node.root().modelType()) {
            case ARAZZO10:
                return true;
            default:
                return false;
        }
    }

    public static boolean isArazzo11Model(Node node) {
        switch (node.root().modelType()) {
            case ARAZZO11:
                return true;
            default:
                return false;
        }
    }

}
