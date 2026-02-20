package org.apache.ignite.client.handler.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see ClientConnectorExtensionConfigurationSchema
 */
public interface ClientConnectorExtensionConfiguration extends NodeConfiguration {
    RootKey<ClientConnectorExtensionConfiguration, ClientConnectorExtensionView, ClientConnectorExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see ClientConnectorExtensionConfigurationSchema#clientConnector
     */
    ClientConnectorConfiguration clientConnector();

    @Override
    ClientConnectorExtensionConfiguration directProxy();
}
