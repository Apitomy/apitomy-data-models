/*
 * Copyright 2019 Red Hat
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.apitomy.datamodels.refs;

import java.util.List;
import java.util.Map;

import io.apitomy.datamodels.models.MappedNode;
import io.apitomy.datamodels.models.Node;
import io.apitomy.datamodels.models.arazzo.ArazzoComponents;
import io.apitomy.datamodels.models.arazzo.ArazzoDocument;
import io.apitomy.datamodels.util.ModelTypeUtil;
import io.apitomy.datamodels.util.NodeUtil;
import io.apitomy.datamodels.util.RegexUtil;

/**
 * A class to help with resolving references.  Handles recursion with loop detection.
 * @author eric.wittmann@gmail.com
 */
public class LocalReferenceResolver implements IReferenceResolver {

    @SuppressWarnings("rawtypes")
    @Override
    public ResolvedReference resolveRef(String $ref, Node from) {
        if ($ref == null || from == null) {
            return null;
        }

        // Handle Arazzo $components.<type>.<name> references
        if ($ref.indexOf("$components.") == 0 && ModelTypeUtil.isArazzoModel(from)) {
            return resolveArazzoComponentRef($ref, from);
        }

        // Only handle internal $refs
        if ($ref.indexOf("#/") != 0) {
            return null;
        }

        // TODO support escaped chars in JSON refs
        // TODO implement a proper reference resolver including external file resolution: https://github.com/EricWittmann/oai-ts-core/issues/8
        List<String[]> split = RegexUtil.findMatches($ref, "([^/]+)/?");
        Object cnode = null;
        for (String[] mi : split) {
            String seg = mi[1];
            if (NodeUtil.equals(seg, "#")) {
                cnode = from.root();
            } else if (cnode != null) {
                if (cnode instanceof MappedNode) {
                    cnode = ((MappedNode) cnode).getItem(seg);
                } else {
                    cnode = NodeUtil.getProperty(cnode, seg);
                }
            }
        }

        if (cnode instanceof Node) {
            return ResolvedReference.fromNode((Node) cnode);
        } else {
            return null;
        }
    }

    private ResolvedReference resolveArazzoComponentRef(String expression, Node from) {
        String remainder = expression.substring("$components.".length());
        int dotIdx = remainder.indexOf('.');
        if (dotIdx <= 0 || dotIdx >= remainder.length() - 1) {
            return null;
        }
        String category = remainder.substring(0, dotIdx);
        String key = remainder.substring(dotIdx + 1);
        ArazzoDocument doc = (ArazzoDocument) from.root();
        ArazzoComponents components = doc.getComponents();
        if (components == null) {
            return null;
        }
        Map<String, ?> targetMap = null;
        if ("inputs".equals(category)) {
            targetMap = components.getInputs();
        } else if ("parameters".equals(category)) {
            targetMap = components.getParameters();
        } else if ("successActions".equals(category)) {
            targetMap = components.getSuccessActions();
        } else if ("failureActions".equals(category)) {
            targetMap = components.getFailureActions();
        }
        if (targetMap == null) {
            return null;
        }
        Object target = targetMap.get(key);
        if (target instanceof Node) {
            return ResolvedReference.fromNode((Node) target);
        }
        return null;
    }
}
