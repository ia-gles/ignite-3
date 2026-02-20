package org.apache.ignite.internal.failure.configuration;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see FailureProcessorExtensionConfigurationSchema
 */
public interface FailureProcessorExtensionConfiguration extends NodeConfiguration {
    RootKey<FailureProcessorExtensionConfiguration, FailureProcessorExtensionView, FailureProcessorExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see FailureProcessorExtensionConfigurationSchema#failureHandler
     */
    FailureProcessorConfiguration failureHandler();

    @Override
    FailureProcessorExtensionConfiguration directProxy();
}
