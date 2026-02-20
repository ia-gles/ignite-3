package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Long;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface BuildIndexReplicaRequestBuilder {
    BuildIndexReplicaRequestBuilder enlistmentConsistencyToken(Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    BuildIndexReplicaRequestBuilder finish(boolean finish);

    boolean finish();

    BuildIndexReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    BuildIndexReplicaRequestBuilder indexId(int indexId);

    int indexId();

    BuildIndexReplicaRequestBuilder rowIds(List<UUID> rowIds);

    List<UUID> rowIds();

    BuildIndexReplicaRequestBuilder tableId(int tableId);

    int tableId();

    BuildIndexReplicaRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    BuildIndexReplicaRequest build();
}
