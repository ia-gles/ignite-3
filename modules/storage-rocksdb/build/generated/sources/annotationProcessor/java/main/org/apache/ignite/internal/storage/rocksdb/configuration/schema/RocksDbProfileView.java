package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import org.apache.ignite.internal.storage.configurations.StorageProfileView;

/**
 * @see RocksDbProfileConfigurationSchema
 */
public interface RocksDbProfileView extends StorageProfileView {
    /**
     * @see RocksDbProfileConfigurationSchema#sizeBytes
     */
    long sizeBytes();

    /**
     * @see RocksDbProfileConfigurationSchema#writeBufferSizeBytes
     */
    long writeBufferSizeBytes();
}
