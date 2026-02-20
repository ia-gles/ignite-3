package org.apache.ignite.internal.raft.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see RaftExtensionConfigurationSchema
 */
public interface RaftExtensionConfiguration extends NodeConfiguration {
    RootKey<RaftExtensionConfiguration, RaftExtensionView, RaftExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see RaftExtensionConfigurationSchema#raft
     */
    RaftConfiguration raft();

    @Override
    RaftExtensionConfiguration directProxy();
}
