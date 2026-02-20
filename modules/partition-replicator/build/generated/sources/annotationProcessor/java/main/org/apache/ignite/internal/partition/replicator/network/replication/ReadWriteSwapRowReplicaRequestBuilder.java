package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.lang.Object;
import java.lang.Throwable;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadWriteSwapRowReplicaRequestBuilder {
    ReadWriteSwapRowReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteSwapRowReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteSwapRowReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteSwapRowReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteSwapRowReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteSwapRowReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteSwapRowReplicaRequestBuilder newBinaryTuple(ByteBuffer newBinaryTuple);

    ByteBuffer newBinaryTuple();

    ReadWriteSwapRowReplicaRequestBuilder oldBinaryTuple(ByteBuffer oldBinaryTuple);

    ByteBuffer oldBinaryTuple();

    ReadWriteSwapRowReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadWriteSwapRowReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadWriteSwapRowReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteSwapRowReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteSwapRowReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteSwapRowReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteSwapRowReplicaRequest build();
}
