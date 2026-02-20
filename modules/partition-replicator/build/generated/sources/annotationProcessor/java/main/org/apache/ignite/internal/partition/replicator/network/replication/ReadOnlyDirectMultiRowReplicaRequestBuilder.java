package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadOnlyDirectMultiRowReplicaRequestBuilder {
    ReadOnlyDirectMultiRowReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadOnlyDirectMultiRowReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadOnlyDirectMultiRowReplicaRequestBuilder primaryKeys(List<ByteBuffer> primaryKeys);

    List<ByteBuffer> primaryKeys();

    ReadOnlyDirectMultiRowReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadOnlyDirectMultiRowReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadOnlyDirectMultiRowReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadOnlyDirectMultiRowReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadOnlyDirectMultiRowReplicaRequest build();
}
