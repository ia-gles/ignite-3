package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface GetEstimatedSizeRequestBuilder {
    GetEstimatedSizeRequestBuilder enlistmentConsistencyToken(Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    GetEstimatedSizeRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    GetEstimatedSizeRequestBuilder tableId(int tableId);

    int tableId();

    GetEstimatedSizeRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    GetEstimatedSizeRequest build();
}
