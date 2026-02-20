package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import org.apache.ignite.internal.storage.configurations.StorageEngineView;

/**
 * @see RocksDbStorageEngineExtensionConfigurationSchema
 */
public interface RocksDbStorageEngineExtensionView extends StorageEngineView {
    /**
     * @see RocksDbStorageEngineExtensionConfigurationSchema#rocksdb
     */
    RocksDbStorageEngineView rocksdb();
}
