package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface ChangePeersAndLearnersAsyncReplicaRequestBuilder {
    ChangePeersAndLearnersAsyncReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ChangePeersAndLearnersAsyncReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ChangePeersAndLearnersAsyncReplicaRequestBuilder pendingAssignments(byte[] pendingAssignments);

    byte[] pendingAssignments();

    ChangePeersAndLearnersAsyncReplicaRequest build();
}
