package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.lang.Object;
import java.lang.Throwable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadWriteMultiRowPkReplicaRequestBuilder {
    ReadWriteMultiRowPkReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteMultiRowPkReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteMultiRowPkReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteMultiRowPkReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteMultiRowPkReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteMultiRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteMultiRowPkReplicaRequestBuilder primaryKeys(List<ByteBuffer> primaryKeys);

    List<ByteBuffer> primaryKeys();

    ReadWriteMultiRowPkReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadWriteMultiRowPkReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadWriteMultiRowPkReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteMultiRowPkReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteMultiRowPkReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteMultiRowPkReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteMultiRowPkReplicaRequest build();
}
