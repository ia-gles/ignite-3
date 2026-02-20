package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import org.apache.ignite.internal.storage.configurations.StorageEngineView;

/**
 * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineExtensionView extends StorageEngineView {
    /**
     * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema#aipersist
     */
    PersistentPageMemoryStorageEngineView aipersist();
}
