package org.apache.ignite.internal.cluster.management.configuration;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see NodeAttributeConfigurationSchema
 */
public interface NodeAttributeConfiguration extends ConfigurationTree<NodeAttributeView, NodeAttributeChange> {
    /**
     * @see NodeAttributeConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    /**
     * @see NodeAttributeConfigurationSchema#attribute
     */
    ConfigurationValue<String> attribute();

    @Override
    NodeAttributeConfiguration directProxy();
}
