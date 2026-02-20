package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.nio.ByteBuffer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface ReadOnlyDirectSingleRowReplicaRequestBuilder {
    ReadOnlyDirectSingleRowReplicaRequestBuilder enlistmentConsistencyToken(
            Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    ReadOnlyDirectSingleRowReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    ReadOnlyDirectSingleRowReplicaRequestBuilder primaryKey(ByteBuffer primaryKey);

    ByteBuffer primaryKey();

    ReadOnlyDirectSingleRowReplicaRequestBuilder requestType(RequestType requestType);

    RequestType requestType();

    ReadOnlyDirectSingleRowReplicaRequestBuilder schemaVersion(int schemaVersion);

    int schemaVersion();

    ReadOnlyDirectSingleRowReplicaRequestBuilder tableId(int tableId);

    int tableId();

    ReadOnlyDirectSingleRowReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    ReadOnlyDirectSingleRowReplicaRequest build();
}
