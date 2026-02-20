package org.apache.ignite.internal.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.configuration.annotation.ConfigurationType;

/**
 * @see NodeConfigurationSchema
 */
public interface NodeConfiguration extends ConfigurationTree<NodeView, NodeChange> {
    RootKey<NodeConfiguration, NodeView, NodeChange> KEY = new RootKey("ignite", ConfigurationType.LOCAL, NodeConfigurationSchema.class, false);

    @Override
    NodeConfiguration directProxy();
}
