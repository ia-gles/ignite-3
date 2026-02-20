package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import java.lang.Integer;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see RocksDbStorageEngineConfigurationSchema
 */
public interface RocksDbStorageEngineConfiguration extends ConfigurationTree<RocksDbStorageEngineView, RocksDbStorageEngineChange> {
    /**
     * @see RocksDbStorageEngineConfigurationSchema#flushDelayMillis
     */
    ConfigurationValue<Integer> flushDelayMillis();

    @Override
    RocksDbStorageEngineConfiguration directProxy();
}
