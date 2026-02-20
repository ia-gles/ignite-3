package org.apache.ignite.internal.replicator.message;

import java.lang.String;
import java.util.UUID;

public interface PrimaryReplicaChangeCommandBuilder {
    PrimaryReplicaChangeCommandBuilder leaseStartTime(long leaseStartTime);

    long leaseStartTime();

    PrimaryReplicaChangeCommandBuilder primaryReplicaNodeId(UUID primaryReplicaNodeId);

    UUID primaryReplicaNodeId();

    PrimaryReplicaChangeCommandBuilder primaryReplicaNodeName(String primaryReplicaNodeName);

    String primaryReplicaNodeName();

    PrimaryReplicaChangeCommand build();
}
