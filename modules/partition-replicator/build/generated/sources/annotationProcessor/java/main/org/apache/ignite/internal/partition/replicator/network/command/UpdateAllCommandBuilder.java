package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Long;
import java.util.Map;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface UpdateAllCommandBuilder {
    UpdateAllCommandBuilder full(boolean full);

    boolean full();

    UpdateAllCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    UpdateAllCommandBuilder leaseStartTime(@Nullable Long leaseStartTime);

    @Nullable Long leaseStartTime();

    UpdateAllCommandBuilder messageRowsToUpdate(
            Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate);

    Map<UUID, TimedBinaryRowMessage> messageRowsToUpdate();

    UpdateAllCommandBuilder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    UpdateAllCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    UpdateAllCommandBuilder commitPartitionId(ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    UpdateAllCommandBuilder txCoordinatorId(UUID txCoordinatorId);

    UUID txCoordinatorId();

    UpdateAllCommandBuilder txId(UUID txId);

    UUID txId();

    UpdateAllCommand build();
}
