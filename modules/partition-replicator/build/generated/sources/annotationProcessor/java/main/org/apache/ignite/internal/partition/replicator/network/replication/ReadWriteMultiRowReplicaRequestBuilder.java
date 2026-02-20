package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.lang.Object;
import java.lang.Throwable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadWriteMultiRowReplicaRequestBuilder {
    ReadWriteMultiRowReplicaRequestBuilder binaryTuples(List<ByteBuffer> binaryTuples);

    List<ByteBuffer> binaryTuples();

    ReadWriteMultiRowReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteMultiRowReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteMultiRowReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteMultiRowReplicaRequestBuilder deleted(@Nullable BitSet deleted);

    @Nullable BitSet deleted();

    ReadWriteMultiRowReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteMultiRowReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteMultiRowReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteMultiRowReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadWriteMultiRowReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadWriteMultiRowReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteMultiRowReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteMultiRowReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteMultiRowReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteMultiRowReplicaRequest build();
}
