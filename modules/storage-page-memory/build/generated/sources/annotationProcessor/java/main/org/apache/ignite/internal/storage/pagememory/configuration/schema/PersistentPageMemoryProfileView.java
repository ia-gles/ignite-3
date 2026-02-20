package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.String;
import org.apache.ignite.internal.storage.configurations.StorageProfileView;

/**
 * @see PersistentPageMemoryProfileConfigurationSchema
 */
public interface PersistentPageMemoryProfileView extends StorageProfileView {
    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#sizeBytes
     */
    long sizeBytes();

    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#replacementMode
     */
    String replacementMode();
}
