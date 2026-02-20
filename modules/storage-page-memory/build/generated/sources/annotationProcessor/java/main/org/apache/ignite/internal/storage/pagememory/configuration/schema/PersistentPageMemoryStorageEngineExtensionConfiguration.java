package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Override;
import org.apache.ignite.internal.storage.configurations.StorageEngineConfiguration;

/**
 * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineExtensionConfiguration extends StorageEngineConfiguration {
    /**
     * @see PersistentPageMemoryStorageEngineExtensionConfigurationSchema#aipersist
     */
    PersistentPageMemoryStorageEngineConfiguration aipersist();

    @Override
    PersistentPageMemoryStorageEngineExtensionConfiguration directProxy();
}
