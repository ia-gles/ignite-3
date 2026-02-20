package org.apache.ignite.internal.cluster.management.raft.commands;

import org.apache.ignite.internal.cluster.management.ClusterState;

public interface InitCmgStateCommandBuilder {
    InitCmgStateCommandBuilder clusterState(ClusterState clusterState);

    ClusterState clusterState();

    InitCmgStateCommandBuilder node(ClusterNodeMessage node);

    ClusterNodeMessage node();

    InitCmgStateCommand build();
}
