package org.apache.ignite.internal.storage.configurations;

import java.lang.Override;
import org.apache.ignite.configuration.ConfigurationTree;
import org.apache.ignite.configuration.NamedConfigurationTree;

/**
 * @see StorageConfigurationSchema
 */
public interface StorageConfiguration extends ConfigurationTree<StorageView, StorageChange> {
    /**
     * @see StorageConfigurationSchema#engines
     */
    StorageEngineConfiguration engines();

    /**
     * @see StorageConfigurationSchema#profiles
     */
    NamedConfigurationTree<StorageProfileConfiguration, StorageProfileView, StorageProfileChange> profiles(
            );

    @Override
    StorageConfiguration directProxy();
}
