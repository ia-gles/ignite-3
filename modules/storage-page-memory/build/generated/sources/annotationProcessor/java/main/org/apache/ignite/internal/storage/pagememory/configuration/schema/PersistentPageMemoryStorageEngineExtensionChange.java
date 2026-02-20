package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.util.function.Consumer;
import org.apache.ignite.internal.storage.configurations.StorageEngineChange;

/**
 * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineExtensionChange extends PersistentPageMemoryStorageEngineExtensionView, StorageEngineChange {
    /**
     * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema#aipersist
     */
    PersistentPageMemoryStorageEngineChange changeAipersist();

    /**
     * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema#aipersist
     */
    PersistentPageMemoryStorageEngineExtensionChange changeAipersist(
            Consumer<PersistentPageMemoryStorageEngineChange> aipersist);
}
