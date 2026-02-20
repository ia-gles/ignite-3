package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.jetbrains.annotations.Nullable;

public interface PutCommandBuilder {
    PutCommandBuilder initiatorTime(HybridTimestamp initiatorTime);

    HybridTimestamp initiatorTime();

    PutCommandBuilder key(ByteBuffer key);

    ByteBuffer key();

    PutCommandBuilder safeTime(@Nullable HybridTimestamp safeTime);

    @Nullable HybridTimestamp safeTime();

    PutCommandBuilder value(ByteBuffer value);

    ByteBuffer value();

    PutCommand build();
}
