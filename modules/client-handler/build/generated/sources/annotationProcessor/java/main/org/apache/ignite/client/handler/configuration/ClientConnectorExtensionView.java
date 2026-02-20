package org.apache.ignite.client.handler.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see ClientConnectorExtensionConfigurationSchema
 */
public interface ClientConnectorExtensionView extends NodeView {
    /**
     * @see ClientConnectorExtensionConfigurationSchema#clientConnector
     */
    ClientConnectorView clientConnector();
}
