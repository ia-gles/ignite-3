package org.apache.ignite.internal.replicator.configuration;

import java.lang.Deprecated;
import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.ClusterChange;

/**
 * @see ReplicationExtensionConfigurationSchema
 */
public interface ReplicationExtensionChange extends ReplicationExtensionView, ClusterChange {
    /**
     * @see ReplicationExtensionConfigurationSchema#replication
     */
    ReplicationChange changeReplication();

    /**
     * @see ReplicationExtensionConfigurationSchema#replication
     */
    ReplicationExtensionChange changeReplication(Consumer<ReplicationChange> replication);

    /**
     * @see ReplicationExtensionConfigurationSchema#storageUpdate
     */
    @Deprecated
    StorageUpdateChange changeStorageUpdate();

    /**
     * @see ReplicationExtensionConfigurationSchema#storageUpdate
     */
    @Deprecated
    ReplicationExtensionChange changeStorageUpdate(Consumer<StorageUpdateChange> storageUpdate);
}
