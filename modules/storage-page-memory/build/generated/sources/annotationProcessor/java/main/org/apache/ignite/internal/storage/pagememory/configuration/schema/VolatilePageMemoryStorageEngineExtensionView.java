package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import org.apache.ignite.internal.storage.configurations.StorageEngineView;

/**
 * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineExtensionView extends StorageEngineView {
    /**
     * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema#aimem
     */
    VolatilePageMemoryStorageEngineView aimem();
}
