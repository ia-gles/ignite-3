package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

/**
 * @see RocksDbStorageEngineConfigurationSchema
 */
public interface RocksDbStorageEngineChange extends RocksDbStorageEngineView {
    /**
     * @see RocksDbStorageEngineConfigurationSchema#flushDelayMillis
     */
    RocksDbStorageEngineChange changeFlushDelayMillis(int flushDelayMillis);
}
