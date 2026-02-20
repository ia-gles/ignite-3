package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

/**
 * @see RocksDbStorageEngineConfigurationSchema
 */
public interface RocksDbStorageEngineView {
    /**
     * @see RocksDbStorageEngineConfigurationSchema#flushDelayMillis
     */
    int flushDelayMillis();
}
