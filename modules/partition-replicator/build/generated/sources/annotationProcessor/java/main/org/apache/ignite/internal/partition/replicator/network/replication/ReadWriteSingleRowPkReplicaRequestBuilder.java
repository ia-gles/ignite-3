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

public interface ReadWriteSingleRowPkReplicaRequestBuilder {
    ReadWriteSingleRowPkReplicaRequestBuilder commitPartitionId(
            ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    ReadWriteSingleRowPkReplicaRequestBuilder coordinatorId(UUID coordinatorId);

    UUID coordinatorId();

    ReadWriteSingleRowPkReplicaRequestBuilder delayedAckProcessor(
            @Nullable BiConsumer<Object, Throwable> delayedAckProcessor);

    @Nullable BiConsumer<Object, Throwable> delayedAckProcessor();

    ReadWriteSingleRowPkReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadWriteSingleRowPkReplicaRequestBuilder full(boolean full);

    boolean full();

    ReadWriteSingleRowPkReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadWriteSingleRowPkReplicaRequestBuilder primaryKey(ByteBuffer primaryKey);

    ByteBuffer primaryKey();

    ReadWriteSingleRowPkReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadWriteSingleRowPkReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadWriteSingleRowPkReplicaRequestBuilder skipDelayedAck(boolean skipDelayedAck);

    boolean skipDelayedAck();

    ReadWriteSingleRowPkReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadWriteSingleRowPkReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadWriteSingleRowPkReplicaRequestBuilder transactionId(UUID transactionId);

    UUID transactionId();

    ReadWriteSingleRowPkReplicaRequest build();
}
