package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see VolatilePageMemoryStorageEngineConfigurationSchema
 */
public interface VolatilePageMemoryStorageEngineConfiguration extends ConfigurationTree<VolatilePageMemoryStorageEngineView, VolatilePageMemoryStorageEngineChange> {
    /**
     * @see VolatilePageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    ConfigurationValue<Integer> pageSizeBytes();

    @Override
    VolatilePageMemoryStorageEngineConfiguration directProxy();
}
