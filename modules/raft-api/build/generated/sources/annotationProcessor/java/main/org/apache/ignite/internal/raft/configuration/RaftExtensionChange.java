package org.apache.ignite.internal.raft.configuration;

import java.util.function.Consumer;
import org.apache.ignite.internal.configuration.NodeChange;

/**
 * @see RaftExtensionConfigurationSchema
 */
public interface RaftExtensionChange extends RaftExtensionView, NodeChange {
    /**
     * @see RaftExtensionConfigurationSchema#raft
     */
    RaftChange changeRaft();

    /**
     * @see RaftExtensionConfigurationSchema#raft
     */
    RaftExtensionChange changeRaft(Consumer<RaftChange> raft);
}
