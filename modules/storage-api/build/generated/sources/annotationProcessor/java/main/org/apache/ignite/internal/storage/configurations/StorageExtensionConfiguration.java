package org.apache.ignite.internal.storage.configurations;

import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.NodeConfiguration;

/**
 * @see StorageExtensionConfigurationSchema
 */
public interface StorageExtensionConfiguration extends NodeConfiguration {
    RootKey<StorageExtensionConfiguration, StorageExtensionView, StorageExtensionChange> KEY = (RootKey) NodeConfiguration.KEY;

    /**
     * @see StorageExtensionConfigurationSchema#storage
     */
    StorageConfiguration storage();

    @Override
    StorageExtensionConfiguration directProxy();
}
