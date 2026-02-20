package org.apache.ignite.internal.storage.rocksdb.configuration.schema;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.storage.configurations.StorageProfileConfiguration;

/**
 * @see RocksDbProfileConfigurationSchema
 */
public interface RocksDbProfileConfiguration extends StorageProfileConfiguration {
    /**
     * @see RocksDbProfileConfigurationSchema#sizeBytes
     */
    ConfigurationValue<Long> sizeBytes();

    /**
     * @see RocksDbProfileConfigurationSchema#writeBufferSizeBytes
     */
    ConfigurationValue<Long> writeBufferSizeBytes();

    @Override
    RocksDbProfileConfiguration directProxy();
}
