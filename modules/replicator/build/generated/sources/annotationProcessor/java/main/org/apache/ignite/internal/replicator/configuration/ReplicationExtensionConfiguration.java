package org.apache.ignite.internal.replicator.configuration;

import java.lang.Deprecated;
import java.lang.Override;
import org.apache.ignite.configuration.RootKey;
import org.apache.ignite.internal.configuration.ClusterConfiguration;

/**
 * @see ReplicationExtensionConfigurationSchema
 */
public interface ReplicationExtensionConfiguration extends ClusterConfiguration {
    RootKey<ReplicationExtensionConfiguration, ReplicationExtensionView, ReplicationExtensionChange> KEY = (RootKey) ClusterConfiguration.KEY;

    /**
     * @see ReplicationExtensionConfigurationSchema#replication
     */
    ReplicationConfiguration replication();

    /**
     * @see ReplicationExtensionConfigurationSchema#storageUpdate
     */
    @Deprecated
    StorageUpdateConfiguration storageUpdate();

    @Override
    ReplicationExtensionConfiguration directProxy();
}
