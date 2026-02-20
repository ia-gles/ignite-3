package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface RemoveAllCommandBuilder {
    RemoveAllCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    RemoveAllCommandBuilder keys(List<ByteBuffer> keys);

    List<ByteBuffer> keys();

    RemoveAllCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    RemoveAllCommand build();
}
