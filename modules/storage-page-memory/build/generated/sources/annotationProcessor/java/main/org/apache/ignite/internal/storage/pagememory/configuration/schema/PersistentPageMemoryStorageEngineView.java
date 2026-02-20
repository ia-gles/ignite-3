package org.apache.ignite.internal.storage.pagememory.configuration.schema;

/**
 * @see PersistentPageMemoryStorageEngineConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineView {
    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    int pageSizeBytes();

    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#checkpoint
     */
    PageMemoryCheckpointView checkpoint();
}
