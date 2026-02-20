package org.apache.ignite.internal.metastorage.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface CompactionCommandBuilder {
    CompactionCommandBuilder compactionRevision(long compactionRevision);

    long compactionRevision();

    CompactionCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    CompactionCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    CompactionCommand build();
}
