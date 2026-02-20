package org.apache.ignite.internal.replicator.message;

public interface AwaitReplicaRequestBuilder {
    AwaitReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    AwaitReplicaRequest build();
}
