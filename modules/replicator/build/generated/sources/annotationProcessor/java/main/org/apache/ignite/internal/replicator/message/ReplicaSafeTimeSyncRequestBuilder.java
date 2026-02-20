package org.apache.ignite.internal.replicator.message;

public interface ReplicaSafeTimeSyncRequestBuilder {
    ReplicaSafeTimeSyncRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReplicaSafeTimeSyncRequest build();
}
