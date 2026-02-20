package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Integer;
import java.util.BitSet;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadOnlyScanRetrieveBatchReplicaRequestBuilder {
    ReadOnlyScanRetrieveBatchReplicaRequestBuilder batchSize(int batchSize);

    int batchSize();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder columnsToInclude(
            @Nullable BitSet columnsToInclude);

    @Nullable BitSet columnsToInclude();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder exactKey(@Nullable BinaryTupleMessage exactKey);

    @Nullable BinaryTupleMessage exactKey();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder flags(int flags);

    int flags();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder indexToUse(@Nullable Integer indexToUse);

    @Nullable Integer indexToUse();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder lowerBoundPrefix(
            @Nullable BinaryTupleMessage lowerBoundPrefix);

    @Nullable BinaryTupleMessage lowerBoundPrefix();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder readTimestamp(HybridTimestamp readTimestamp);

    HybridTimestamp readTimestamp();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder scanId(long scanId);

    long scanId();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadOnlyScanRetrieveBatchReplicaRequestBuilder upperBoundPrefix(
            @Nullable BinaryTupleMessage upperBoundPrefix);

    @Nullable BinaryTupleMessage upperBoundPrefix();

    ReadOnlyScanRetrieveBatchReplicaRequest build();
}
