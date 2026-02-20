package org.apache.ignite.internal.metastorage.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface EvictIdempotentCommandsCacheCommandBuilder {
    EvictIdempotentCommandsCacheCommandBuilder evictionTimestamp(HybridTimestamp evictionTimestamp);

    HybridTimestamp evictionTimestamp();

    EvictIdempotentCommandsCacheCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    EvictIdempotentCommandsCacheCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    EvictIdempotentCommandsCacheCommand build();
}
