package org.apache.ignite.internal.tx.message;

import java.lang.Long;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface TxFinishReplicaRequestBuilder {
    TxFinishReplicaRequestBuilder commit(boolean commit);

    boolean commit();

    TxFinishReplicaRequestBuilder commitPartitionId(ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    TxFinishReplicaRequestBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxFinishReplicaRequestBuilder enlistmentConsistencyToken(Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    TxFinishReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    TxFinishReplicaRequestBuilder groups(
            Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups);

    Map<ReplicationGroupIdMessage, PartitionEnlistmentMessage> groups();

    TxFinishReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TxFinishReplicaRequestBuilder txId(UUID txId);

    UUID txId();

    TxFinishReplicaRequest build();
}
