package org.apache.ignite.internal.partition.replicator.network.replication;

import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder {
    UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    UpdateMinimumActiveTxBeginTimeReplicaRequestBuilder timestamp(long timestamp);

    long timestamp();

    UpdateMinimumActiveTxBeginTimeReplicaRequest build();
}
