package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see PersistentPageMemoryStorageEngineConfigurationSchema
 */
public interface PersistentPageMemoryStorageEngineConfiguration extends ConfigurationTree<PersistentPageMemoryStorageEngineView, PersistentPageMemoryStorageEngineChange> {
    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#pageSizeBytes
     */
    ConfigurationValue<Integer> pageSizeBytes();

    /**
     * @see PersistentPageMemoryStorageEngineConfigurationSchema#checkpoint
     */
    PageMemoryCheckpointConfiguration checkpoint();

    @Override
    PersistentPageMemoryStorageEngineConfiguration directProxy();
}
