package org.apache.ignite.internal.configuration;

import java.lang.Deprecated;
import java.lang.Override;
import org.apache.ignite.configuration.RootKey;

/**
 * @see SystemDistributedExtensionConfigurationSchema
 */
public interface SystemDistributedExtensionConfiguration extends ClusterConfiguration {
    RootKey<SystemDistributedExtensionConfiguration, SystemDistributedExtensionView, SystemDistributedExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see SystemDistributedExtensionConfigurationSchema#system
     */
    SystemDistributedConfiguration system();

    /**
     * @see SystemDistributedExtensionConfigurationSchema#metaStorage
     */
    @Deprecated
    MetaStorageConfiguration metaStorage();

    @Override
    SystemDistributedExtensionConfiguration directProxy();
}
