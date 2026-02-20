package org.apache.ignite.internal.cluster.management.network.messages;

import org.apache.ignite.internal.cluster.management.ClusterState;

public interface ClusterStateMessageBuilder {
    ClusterStateMessageBuilder clusterState(ClusterState clusterState);

    ClusterState clusterState();

    ClusterStateMessage build();
}
