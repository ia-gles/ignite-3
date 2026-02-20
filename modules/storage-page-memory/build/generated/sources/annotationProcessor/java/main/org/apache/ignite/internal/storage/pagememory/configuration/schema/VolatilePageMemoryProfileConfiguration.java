package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Long;
import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.storage.configurations.StorageProfileConfiguration;

/**
 * @see VolatilePageMemoryProfileConfigurationSchema
 */
public interface VolatilePageMemoryProfileConfiguration extends StorageProfileConfiguration {
    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#initSizeBytes
     */
    ConfigurationValue<Long> initSizeBytes();

    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#maxSizeBytes
     */
    ConfigurationValue<Long> maxSizeBytes();

    @Override
    VolatilePageMemoryProfileConfiguration directProxy();
}
