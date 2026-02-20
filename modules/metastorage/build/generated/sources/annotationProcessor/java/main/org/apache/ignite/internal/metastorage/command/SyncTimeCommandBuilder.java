package org.apache.ignite.internal.metastorage.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface SyncTimeCommandBuilder {
    SyncTimeCommandBuilder initiatorTerm(long initiatorTerm);

    long initiatorTerm();

    SyncTimeCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    SyncTimeCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    SyncTimeCommand build();
}
