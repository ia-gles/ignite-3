package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import java.lang.Override;
import org.apache.ignite.internal.storage.configurations.StorageEngineConfiguration;

/**
 * @see RocksDbStorageEngineExtensionConfigurationSchema
 */
public interface RocksDbStorageEngineExtensionConfiguration extends StorageEngineConfiguration {
    /**
     * @see RocksDbStorageEngineExtensionConfigurationSchema#rocksdb
     */
    RocksDbStorageEngineConfiguration rocksdb();

    @Override
    RocksDbStorageEngineExtensionConfiguration directProxy();
}
