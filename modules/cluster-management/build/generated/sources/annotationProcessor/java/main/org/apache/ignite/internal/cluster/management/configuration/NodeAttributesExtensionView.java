package org.apache.ignite.internal.cluster.management.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see NodeAttributesExtensionConfigurationSchema
 */
public interface NodeAttributesExtensionView extends NodeView {
    /**
     * @see NodeAttributesExtensionConfigurationSchema#nodeAttributes
     */
    NodeAttributesView nodeAttributes();
}
