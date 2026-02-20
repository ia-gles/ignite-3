package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.util.function.Consumer;
import org.apache.ignite.internal.storage.configurations.StorageEngineChange;

/**
 * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineExtensionChange extends VolatilePageMemoryStorageEngineExtensionView, StorageEngineChange {
    /**
     * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema#aimem
     */
    VolatilePageMemoryStorageEngineChange changeAimem();

    /**
     * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema#aimem
     */
    VolatilePageMemoryStorageEngineExtensionChange changeAimem(
            Consumer<VolatilePageMemoryStorageEngineChange> aimem);
}
