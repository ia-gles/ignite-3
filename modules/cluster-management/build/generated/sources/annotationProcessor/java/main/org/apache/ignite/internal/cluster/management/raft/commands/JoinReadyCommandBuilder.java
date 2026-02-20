package org.apache.ignite.internal.cluster.management.raft.commands;

public interface JoinReadyCommandBuilder {
    JoinReadyCommandBuilder node(ClusterNodeMessage node);

    ClusterNodeMessage node();

    JoinReadyCommand build();
}
