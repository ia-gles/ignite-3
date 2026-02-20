package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface RemoveByPrefixCommandBuilder {
    RemoveByPrefixCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    RemoveByPrefixCommandBuilder prefix(ByteBuffer prefix);

    ByteBuffer prefix();

    RemoveByPrefixCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    RemoveByPrefixCommand build();
}
