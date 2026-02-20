package org.apache.ignite.client.handler.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see ClientConnectorExtensionConfigurationSchema
 */
public interface ClientConnectorExtensionChange extends ClientConnectorExtensionView, NodeChange {
    /**
     * @see ClientConnectorExtensionConfigurationSchema#clientConnector
     */
    ClientConnectorChange changeClientConnector();

    /**
     * @see ClientConnectorExtensionConfigurationSchema#clientConnector
     */
    ClientConnectorExtensionChange changeClientConnector(
            Consumer<ClientConnectorChange> clientConnector);
}
