package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Throwable;
import java.util.BitSet;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadWriteScanRetrieveBatchReplicaRequestBuilder {
    ReadWriteScanRetrieveBatchReplicaRequestBuilder batchSize(int batchSize);

    int batchSize();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder columnsToInclude(
            @Nullable BitSet columnsToInclude);

    @Nullable BitSet columnsToInclude();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder exactKey(@Nullable BinaryTupleMessage exactKey);

    @Nullable BinaryTupleMessage exactKey();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder flags(int flags);

    int flags();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder indexToUse(@Nullable Integer indexToUse);

    @Nullable Integer indexToUse();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder lowerBoundPrefix(
            @Nullable BinaryTupleMessage lowerBoundPrefix);

    @Nullable BinaryTupleMessage lowerBoundPrefix();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder scanId(long scanId);

    long scanId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteScanRetrieveBatchReplicaRequestBuilder upperBoundPrefix(
            @Nullable BinaryTupleMessage upperBoundPrefix);

    @Nullable BinaryTupleMessage upperBoundPrefix();

    ReadWriteScanRetrieveBatchReplicaRequest build();
}
