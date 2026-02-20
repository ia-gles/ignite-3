package org.apache.ignite.internal.raft.configuration;

import org.apache.ignite.internal.configuration.NodeView;

/**
 * @see RaftExtensionConfigurationSchema
 */
public interface RaftExtensionView extends NodeView {
    /**
     * @see RaftExtensionConfigurationSchema#raft
     */
    RaftView raft();
}
