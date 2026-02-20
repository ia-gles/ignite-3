package org.apache.ignite.internal.compute.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see ComputeExtensionConfigurationSchema
 */
public interface ComputeExtensionConfiguration extends NodeConfiguration {
    RootKey<ComputeExtensionConfiguration, ComputeExtensionView, ComputeExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see ComputeExtensionConfigurationSchema#compute
     */
    ComputeConfiguration compute();

    @Override
    ComputeExtensionConfiguration directProxy();
}
