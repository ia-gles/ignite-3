package org.apache.ignite.internal.network.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see NetworkExtensionConfigurationSchema
 */
public interface NetworkExtensionChange extends NetworkExtensionView, NodeChange {
    /**
     * @see NetworkExtensionConfigurationSchema#network
     */
    NetworkChange changeNetwork();

    /**
     * @see NetworkExtensionConfigurationSchema#network
     */
    NetworkExtensionChange changeNetwork(Consumer<NetworkChange> network);
}
