package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.storage.configurations.StorageProfileChange;

/**
 * @see RocksDbProfileConfigurationSchema
 */
public interface RocksDbProfileChange extends RocksDbProfileView, StorageProfileChange, PolymorphicChange {
    /**
     * @see RocksDbProfileConfigurationSchema#sizeBytes
     */
    RocksDbProfileChange changeSizeBytes(long sizeBytes);

    /**
     * @see RocksDbProfileConfigurationSchema#writeBufferSizeBytes
     */
    RocksDbProfileChange changeWriteBufferSizeBytes(long writeBufferSizeBytes);
}
