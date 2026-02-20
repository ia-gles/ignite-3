package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationValue;
import org.apache.ignite.internal.storage.configurations.StorageProfileConfiguration;

/**
 * @see PersistentPageMemoryProfileConfigurationSchema
 */
public interface PersistentPageMemoryProfileConfiguration extends StorageProfileConfiguration {
    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#sizeBytes
     */
    ConfigurationValue<Long> sizeBytes();

    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#replacementMode
     */
    ConfigurationValue<String> replacementMode();

    @Override
    PersistentPageMemoryProfileConfiguration directProxy();
}
