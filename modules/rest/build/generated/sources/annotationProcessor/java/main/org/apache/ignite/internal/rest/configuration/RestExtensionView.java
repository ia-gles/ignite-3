package org.apache.ignite.internal.rest.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see RestExtensionConfigurationSchema
 */
public interface RestExtensionView extends NodeView {
    /**
     * @see RestExtensionConfigurationSchema#rest
     */
    RestView rest();
}
