package org.apache.ignite.internal.storage.pagememory.configuration.schema;

import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;
import org.apache.ignite.internal.storage.configurations.StorageProfileChange;

/**
 * @see PersistentPageMemoryProfileConfigurationSchema
 */
public interface PersistentPageMemoryProfileChange extends PersistentPageMemoryProfileView, StorageProfileChange, PolymorphicChange {
    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#sizeBytes
     */
    PersistentPageMemoryProfileChange changeSizeBytes(long sizeBytes);

    /**
     * @see PersistentPageMemoryProfileConfigurationSchema#replacementMode
     */
    PersistentPageMemoryProfileChange changeReplacementMode(String replacementMode);
}
