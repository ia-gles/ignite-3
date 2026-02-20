package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface PutAllCommandBuilder {
    PutAllCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    PutAllCommandBuilder keys(List<ByteBuffer> keys);

    List<ByteBuffer> keys();

    PutAllCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    PutAllCommandBuilder values(List<ByteBuffer> values);

    List<ByteBuffer> values();

    PutAllCommand build();
}
