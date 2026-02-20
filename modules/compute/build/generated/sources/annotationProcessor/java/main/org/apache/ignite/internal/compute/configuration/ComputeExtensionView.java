package org.apache.ignite.internal.compute.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see ComputeExtensionConfigurationSchema
 */
public interface ComputeExtensionView extends NodeView {
    /**
     * @see ComputeExtensionConfigurationSchema#compute
     */
    ComputeView compute();
}
