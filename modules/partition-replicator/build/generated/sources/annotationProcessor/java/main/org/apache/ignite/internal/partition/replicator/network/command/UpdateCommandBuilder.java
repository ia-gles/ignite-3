package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.jetbrains.annotations.Nullable;

public interface UpdateCommandBuilder {
    UpdateCommandBuilder full(boolean full);

    boolean full();

    UpdateCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    UpdateCommandBuilder leaseStartTime(@Nullable Long leaseStartTime);

    @Nullable Long leaseStartTime();

    UpdateCommandBuilder messageRowToUpdate(@Nullable TimedBinaryRowMessage messageRowToUpdate);

    @Nullable TimedBinaryRowMessage messageRowToUpdate();

    UpdateCommandBuilder requiredCatalogVersion(int requiredCatalogVersion);

    int requiredCatalogVersion();

    UpdateCommandBuilder rowUuid(UUID rowUuid);

    UUID rowUuid();

    UpdateCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    UpdateCommandBuilder commitPartitionId(ReplicationGroupIdMessage commitPartitionId);

    ReplicationGroupIdMessage commitPartitionId();

    UpdateCommandBuilder txCoordinatorId(UUID txCoordinatorId);

    UUID txCoordinatorId();

    UpdateCommandBuilder txId(UUID txId);

    UUID txId();

    UpdateCommand build();
}
