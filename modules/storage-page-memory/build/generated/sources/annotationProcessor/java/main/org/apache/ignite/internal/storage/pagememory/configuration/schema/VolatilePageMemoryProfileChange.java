package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.storage.configurations.StorageProfileChange;

/**
 * @see VolatilePageMemoryProfileConfigurationSchema
 */
public interface VolatilePageMemoryProfileChange extends VolatilePageMemoryProfileView, StorageProfileChange, PolymorphicChange {
    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#initSizeBytes
     */
    VolatilePageMemoryProfileChange changeInitSizeBytes(long initSizeBytes);

    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#maxSizeBytes
     */
    VolatilePageMemoryProfileChange changeMaxSizeBytes(long maxSizeBytes);
}
