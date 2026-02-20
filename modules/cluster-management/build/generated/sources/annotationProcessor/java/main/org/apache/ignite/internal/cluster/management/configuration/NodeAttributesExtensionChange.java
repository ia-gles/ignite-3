package org.apache.ignite.internal.cluster.management.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see NodeAttributesExtensionConfigurationSchema
 */
public interface NodeAttributesExtensionChange extends NodeAttributesExtensionView, NodeChange {
    /**
     * @see NodeAttributesExtensionConfigurationSchema#nodeAttributes
     */
    NodeAttributesChange changeNodeAttributes();

    /**
     * @see NodeAttributesExtensionConfigurationSchema#nodeAttributes
     */
    NodeAttributesExtensionChange changeNodeAttributes(
            Consumer<NodeAttributesChange> nodeAttributes);
}
