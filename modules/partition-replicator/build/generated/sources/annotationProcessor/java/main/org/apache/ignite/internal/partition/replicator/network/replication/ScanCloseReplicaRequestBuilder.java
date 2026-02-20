package org.apache.ignite.internal.partition.replicator.network.replication;

import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ScanCloseReplicaRequestBuilder {
    ScanCloseReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ScanCloseReplicaRequestBuilder scanId(long scanId);

    long scanId();

    ScanCloseReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ScanCloseReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ScanCloseReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ScanCloseReplicaRequest build();
}
