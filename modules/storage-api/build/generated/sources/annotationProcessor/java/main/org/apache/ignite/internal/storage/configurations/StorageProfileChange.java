package org.apache.ignite.internal.storage.configurations;

import java.lang.Class;
import java.lang.String;
import org.apache.ignite.configuration.PolymorphicChange;

/**
 * @see StorageProfileConfigurationSchema
 */
public interface StorageProfileChange extends StorageProfileView {
    <T extends StorageProfileChange & PolymorphicChange> T convert(Class<T> changeClass);

    StorageProfileChange convert(String polymorphicTypeId);
}
