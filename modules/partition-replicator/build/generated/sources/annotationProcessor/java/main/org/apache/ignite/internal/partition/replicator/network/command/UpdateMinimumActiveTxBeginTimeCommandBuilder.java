package org.apache.ignite.internal.partition.replicator.network.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface UpdateMinimumActiveTxBeginTimeCommandBuilder {
    UpdateMinimumActiveTxBeginTimeCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    UpdateMinimumActiveTxBeginTimeCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    UpdateMinimumActiveTxBeginTimeCommandBuilder timestamp(long timestamp);

    long timestamp();

    UpdateMinimumActiveTxBeginTimeCommand build();
}
