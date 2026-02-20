package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.String;
import org.apache.ignite.internal.cluster.management.ClusterTag;

public interface JoinRequestCommandBuilder {
    JoinRequestCommandBuilder clusterTag(ClusterTag clusterTag);

    ClusterTag clusterTag();

    JoinRequestCommandBuilder node(ClusterNodeMessage node);

    ClusterNodeMessage node();

    JoinRequestCommandBuilder version(String version);

    String version();

    JoinRequestCommand build();
}
