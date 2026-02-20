package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import java.util.function.Consumer;
import org.apache.ignite.internal.storage.configurations.StorageEngineChange;

/**
 * @see RocksDbStorageEngineExtensionConfigurationSchema
 */
public interface RocksDbStorageEngineExtensionChange extends RocksDbStorageEngineExtensionView, StorageEngineChange {
    /**
     * @see RocksDbStorageEngineExtensionConfigurationSchema#rocksdb
     */
    RocksDbStorageEngineChange changeRocksdb();

    /**
     * @see RocksDbStorageEngineExtensionConfigurationSchema#rocksdb
     */
    RocksDbStorageEngineExtensionChange changeRocksdb(Consumer<RocksDbStorageEngineChange> rocksdb);
}
