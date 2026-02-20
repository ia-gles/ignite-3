package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import org.apache.ignite.internal.storage.configurations.StorageProfileView;

/**
 * @see VolatilePageMemoryProfileConfigurationSchema
 */
public interface VolatilePageMemoryProfileView extends StorageProfileView {
    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#initSizeBytes
     */
    long initSizeBytes();

    /**
     * @see VolatilePageMemoryProfileConfigurationSchema#maxSizeBytes
     */
    long maxSizeBytes();
}
