package org.apache.ignite.internal.tx.message;

import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface TxStateCommitPartitionRequestBuilder {
    TxStateCommitPartitionRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    TxStateCommitPartitionRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    TxStateCommitPartitionRequestBuilder txId(UUID txId);

    UUID txId();

    TxStateCommitPartitionRequest build();
}
