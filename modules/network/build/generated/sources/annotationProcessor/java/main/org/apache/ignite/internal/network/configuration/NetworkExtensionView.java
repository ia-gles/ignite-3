package org.apache.ignite.internal.network.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see NetworkExtensionConfigurationSchema
 */
public interface NetworkExtensionView extends NodeView {
    /**
     * @see NetworkExtensionConfigurationSchema#network
     */
    NetworkView network();
}
