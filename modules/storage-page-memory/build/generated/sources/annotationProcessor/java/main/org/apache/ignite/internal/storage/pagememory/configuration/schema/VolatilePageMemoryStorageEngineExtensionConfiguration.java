package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Override;
import org.apache.ignite.internal.storage.configurations.StorageEngineConfiguration;

/**
 * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineExtensionConfiguration extends StorageEngineConfiguration {
    /**
     * @see VolatilePageMemoryStorageEngineExtensionConfigurationSchema#aimem
     */
    VolatilePageMemoryStorageEngineConfiguration aimem();

    @Override
    VolatilePageMemoryStorageEngineExtensionConfiguration directProxy();
}
