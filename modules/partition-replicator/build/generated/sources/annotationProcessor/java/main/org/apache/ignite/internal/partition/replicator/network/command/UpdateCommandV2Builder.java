package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface UpdateCommandV2Builder {
    UpdateCommandV2Builder full(boolean full);

    boolean full();

    UpdateCommandV2Builder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    UpdateCommandV2Builder leaseStartTime(@Nullable Long leaseStartTime);

    @Nullable Long leaseStartTime();

    UpdateCommandV2Builder messageRowToUpdate(@Nullable TimedBinaryRowMessage messageRowToUpdate);

    @Nullable TimedBinaryRowMessage messageRowToUpdate();

    UpdateCommandV2Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    UpdateCommandV2Builder rowUuid(UUID rowUuid);

    UUID rowUuid();

    UpdateCommandV2Builder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    UpdateCommandV2Builder tableId(int tableId);

    int tableId();

    UpdateCommandV2Builder commitPartitionId(ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    UpdateCommandV2Builder txCoordinatorId(UUID txCoordinatorId);

    UUID txCoordinatorId();

    UpdateCommandV2Builder txId(UUID txId);

    UUID txId();

    UpdateCommandV2 build();
}
