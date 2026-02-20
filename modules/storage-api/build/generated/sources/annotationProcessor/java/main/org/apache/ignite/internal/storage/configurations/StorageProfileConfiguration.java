package org.apache.ignite.internal.storage.configurations;

import java.lang.Override;
import java.lang.String;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.ConfigurationValue;

/**
 * @see StorageProfileConfigurationSchema
 */
public interface StorageProfileConfiguration extends ConfigurationTree<StorageProfileView, StorageProfileChange> {
    /**
     * @see StorageProfileConfigurationSchema#engine
     */
    ConfigurationValue<String> engine();

    /**
     * @see StorageProfileConfigurationSchema#name
     */
    ConfigurationValue<String> name();

    @Override
    StorageProfileConfiguration directProxy();
}
