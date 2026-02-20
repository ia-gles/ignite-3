package org.apache.ignite.internal.failure.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see FailureProcessorExtensionConfigurationSchema
 */
public interface FailureProcessorExtensionChange extends FailureProcessorExtensionView, NodeChange {
    /**
     * @see FailureProcessorExtensionConfigurationSchema#failureHandler
     */
    FailureProcessorChange changeFailureHandler();

    /**
     * @see FailureProcessorExtensionConfigurationSchema#failureHandler
     */
    FailureProcessorExtensionChange changeFailureHandler(
            Consumer<FailureProcessorChange> failureHandler);
}
