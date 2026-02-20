package org.apache.ignite.internal.cluster.management.configuration;

import java.lang.String;

/**
 * @see NodeAttributeConfigurationSchema
 */
public interface NodeAttributeView {
    /**
     * @see NodeAttributeConfigurationSchema#name
     */
    String name();

    /**
     * @see NodeAttributeConfigurationSchema#attribute
     */
    String attribute();
}
