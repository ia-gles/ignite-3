package org.apache.ignite.internal.cluster.management.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see NodeAttributesExtensionConfigurationSchema
 */
public interface NodeAttributesExtensionConfiguration extends NodeConfiguration {
    RootKey<NodeAttributesExtensionConfiguration, NodeAttributesExtensionView, NodeAttributesExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see NodeAttributesExtensionConfigurationSchema#nodeAttributes
     */
    NodeAttributesConfiguration nodeAttributes();

    @Override
    NodeAttributesExtensionConfiguration directProxy();
}
