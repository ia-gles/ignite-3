package org.apache.ignite.internal.storage.configurations;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see StorageExtensionConfigurationSchema
 */
public interface StorageExtensionView extends NodeView {
    /**
     * @see StorageExtensionConfigurationSchema#storage
     */
    StorageView storage();
}
