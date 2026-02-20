package org.apache.ignite.internal.compute.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see ComputeExtensionConfigurationSchema
 */
public interface ComputeExtensionChange extends ComputeExtensionView, NodeChange {
    /**
     * @see ComputeExtensionConfigurationSchema#compute
     */
    ComputeChange changeCompute();

    /**
     * @see ComputeExtensionConfigurationSchema#compute
     */
    ComputeExtensionChange changeCompute(Consumer<ComputeChange> compute);
}
