package org.apache.ignite.internal.network.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see NetworkExtensionConfigurationSchema
 */
public interface NetworkExtensionConfiguration extends NodeConfiguration {
    RootKey<NetworkExtensionConfiguration, NetworkExtensionView, NetworkExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see NetworkExtensionConfigurationSchema#network
     */
    NetworkConfiguration network();

    @Override
    NetworkExtensionConfiguration directProxy();
}
