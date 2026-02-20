package org.apache.ignite.internal.tx.message;

import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface TableWriteIntentSwitchReplicaRequestBuilder {
    TableWriteIntentSwitchReplicaRequestBuilder commit(boolean commit);

    boolean commit();

    TableWriteIntentSwitchReplicaRequestBuilder commitTimestamp(
            @Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TableWriteIntentSwitchReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    TableWriteIntentSwitchReplicaRequestBuilder tableId(int tableId);

    int tableId();

    TableWriteIntentSwitchReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TableWriteIntentSwitchReplicaRequestBuilder txId(UUID txId);

    UUID txId();

    TableWriteIntentSwitchReplicaRequest build();
}
