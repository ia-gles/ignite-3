package org.apache.ignite.internal.cluster.management.raft.commands;

import java.util.Set;

public interface NodesLeaveCommandBuilder {
    NodesLeaveCommandBuilder nodes(Set<ClusterNodeMessage> nodes);

    Set<ClusterNodeMessage> nodes();

    NodesLeaveCommand build();
}
