package org.apache.ignite.internal.storage.configurations;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see StorageExtensionConfigurationSchema
 */
public interface StorageExtensionChange extends StorageExtensionView, NodeChange {
    /**
     * @see StorageExtensionConfigurationSchema#storage
     */
    StorageChange changeStorage();

    /**
     * @see StorageExtensionConfigurationSchema#storage
     */
    StorageExtensionChange changeStorage(Consumer<StorageChange> storage);
}
