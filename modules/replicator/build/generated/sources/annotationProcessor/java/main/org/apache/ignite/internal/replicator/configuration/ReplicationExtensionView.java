package org.apache.ignite.internal.replicator.configuration;

import java.lang.Deprecated;
import org.apache.ignite.internal.configuration.ClusterView;

/**
 * @see ReplicationExtensionConfigurationSchema
 */
public interface ReplicationExtensionView extends ClusterView {
    /**
     * @see ReplicationExtensionConfigurationSchema#replication
     */
    ReplicationView replication();

    /**
     * @see ReplicationExtensionConfigurationSchema#storageUpdate
     */
    @Deprecated
    StorageUpdateView storageUpdate();
}
