package org.apache.ignite.internal.cluster.management.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.NamedConfigurationTree;

/**
 * @see NodeAttributesConfigurationSchema
 */
public interface NodeAttributesConfiguration extends ConfigurationTree<NodeAttributesView, NodeAttributesChange> {
    /**
     * @see NodeAttributesConfigurationSchema#nodeAttributes
     */
    NamedConfigurationTree<NodeAttributeConfiguration, NodeAttributeView, NodeAttributeChange> nodeAttributes(
            );

    @Override
    NodeAttributesConfiguration directProxy();
}
