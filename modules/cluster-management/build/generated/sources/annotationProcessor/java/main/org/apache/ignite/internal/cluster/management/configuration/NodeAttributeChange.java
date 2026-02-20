package org.apache.ignite.internal.cluster.management.configuration;

import java.lang.String;

/**
 * @see NodeAttributeConfigurationSchema
 */
public interface NodeAttributeChange extends NodeAttributeView {
    /**
     * @see NodeAttributeConfigurationSchema#attribute
     */
    NodeAttributeChange changeAttribute(String attribute);
}
