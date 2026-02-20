package org.apache.ignite.internal.storage.configurations;

import java.lang.String;

/**
 * @see StorageProfileConfigurationSchema
 */
public interface StorageProfileView {
    /**
     * @see StorageProfileConfigurationSchema#engine
     */
    String engine();

    /**
     * @see StorageProfileConfigurationSchema#name
     */
    String name();
}
