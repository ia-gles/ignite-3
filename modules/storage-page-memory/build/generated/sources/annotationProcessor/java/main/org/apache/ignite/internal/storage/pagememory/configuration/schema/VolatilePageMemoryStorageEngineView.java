package org.apache.ignite.internal.storage.pagememory.configuration.schema;

/**
 * @see VolatilePageMemoryStorageEngineConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineView {
    /**
     * @see VolatilePageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    int pageSizeBytes();
}
