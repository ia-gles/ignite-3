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

public interface ReadWriteSingleRowReplicaRequestBuilder {
    ReadWriteSingleRowReplicaRequestBuilder binaryTuple(ByteBuffer binaryTuple);

    ByteBuffer binaryTuple();

    ReadWriteSingleRowReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteSingleRowReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteSingleRowReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteSingleRowReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteSingleRowReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteSingleRowReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteSingleRowReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadWriteSingleRowReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadWriteSingleRowReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteSingleRowReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteSingleRowReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteSingleRowReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteSingleRowReplicaRequest build();
}
