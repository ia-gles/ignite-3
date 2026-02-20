package org.apache.ignite.internal.partition.replicator.network.replication;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadOnlyMultiRowPkReplicaRequestBuilder {
    ReadOnlyMultiRowPkReplicaRequestBuilder coordinatorId(@Nullable UUID coordinatorId);

    @Nullable UUID coordinatorId();

    ReadOnlyMultiRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadOnlyMultiRowPkReplicaRequestBuilder primaryKeys(List<ByteBuffer> primaryKeys);

    List<ByteBuffer> primaryKeys();

    ReadOnlyMultiRowPkReplicaRequestBuilder readTimestamp(HybridTimestamp readTimestamp);

    HybridTimestamp readTimestamp();

    ReadOnlyMultiRowPkReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadOnlyMultiRowPkReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadOnlyMultiRowPkReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadOnlyMultiRowPkReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadOnlyMultiRowPkReplicaRequestBuilder transactionId(@Nullable UUID transactionId);

    @Nullable UUID transactionId();

    ReadOnlyMultiRowPkReplicaRequest build();
}
