package org.apache.ignite.internal.failure.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see FailureProcessorExtensionConfigurationSchema
 */
public interface FailureProcessorExtensionView extends NodeView {
    /**
     * @see FailureProcessorExtensionConfigurationSchema#failureHandler
     */
    FailureProcessorView failureHandler();
}
