package org.apache.ignite.internal.replicator.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface SafeTimeSyncCommandBuilder {
    SafeTimeSyncCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    SafeTimeSyncCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    SafeTimeSyncCommand build();
}
