package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Long;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface UpdateAllCommandV2Builder {
    UpdateAllCommandV2Builder full(boolean full);

    boolean full();

    UpdateAllCommandV2Builder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    UpdateAllCommandV2Builder leaseStartTime(@Nullable Long leaseStartTime);

    @Nullable Long leaseStartTime();

    UpdateAllCommandV2Builder messageRowsToUpdate(
            Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate);

    Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate();

    UpdateAllCommandV2Builder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    UpdateAllCommandV2Builder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    UpdateAllCommandV2Builder tableId(int tableId);

    int tableId();

    UpdateAllCommandV2Builder commitPartitionId(ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    UpdateAllCommandV2Builder txCoordinatorId(UUID txCoordinatorId);

    UUID txCoordinatorId();

    UpdateAllCommandV2Builder txId(UUID txId);

    UUID txId();

    UpdateAllCommandV2 build();
}
