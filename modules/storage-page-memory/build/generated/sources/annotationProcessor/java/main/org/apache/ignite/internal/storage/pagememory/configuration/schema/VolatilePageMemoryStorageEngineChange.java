package org.apache.ignite.internal.storage.pagememory.configuration.schema;

/**
 * @see VolatilePageMemoryStorageEngineConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineChange extends VolatilePageMemoryStorageEngineView {
    /**
     * @see VolatilePageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    VolatilePageMemoryStorageEngineChange changePageSizeBytes(int pageSizeBytes);
}
