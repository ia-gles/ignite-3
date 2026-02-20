package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.util.function.Consumer;

/**
 * @see PersistentPageMemoryStorageEngineConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineChange extends PersistentPageMemoryStorageEngineView {
    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    PersistentPageMemoryStorageEngineChange changePageSizeBytes(int pageSizeBytes);

    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#checkpoint
     */
    PageMemoryCheckpointChange changeCheckpoint();

    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#checkpoint
     */
    PersistentPageMemoryStorageEngineChange changeCheckpoint(
            Consumer<PageMemoryCheckpointChange> checkpoint);
}
