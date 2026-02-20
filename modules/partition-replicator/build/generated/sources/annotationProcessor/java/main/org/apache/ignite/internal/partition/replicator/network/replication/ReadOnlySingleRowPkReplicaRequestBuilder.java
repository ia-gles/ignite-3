package org.apache.ignite.internal.partition.replicator.network.replication;

import java.nio.ByteBuffer;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadOnlySingleRowPkReplicaRequestBuilder {
    ReadOnlySingleRowPkReplicaRequestBuilder coordinatorId(@Nullable UUID coordinatorId);

    @Nullable UUID coordinatorId();

    ReadOnlySingleRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadOnlySingleRowPkReplicaRequestBuilder primaryKey(ByteBuffer primaryKey);

    ByteBuffer primaryKey();

    ReadOnlySingleRowPkReplicaRequestBuilder readTimestamp(HybridTimestamp readTimestamp);

    HybridTimestamp readTimestamp();

    ReadOnlySingleRowPkReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadOnlySingleRowPkReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadOnlySingleRowPkReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadOnlySingleRowPkReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadOnlySingleRowPkReplicaRequestBuilder transactionId(@Nullable UUID transactionId);

    @Nullable UUID transactionId();

    ReadOnlySingleRowPkReplicaRequest build();
}
