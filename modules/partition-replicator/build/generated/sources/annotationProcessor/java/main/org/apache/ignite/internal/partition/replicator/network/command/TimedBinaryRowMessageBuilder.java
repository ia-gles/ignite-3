package org.apache.ignite.internal.partition.replicator.network.command;

import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;
import org.jetbrains.annotations.Nullable;

public interface TimedBinaryRowMessageBuilder {
    TimedBinaryRowMessageBuilder binaryRowMessage(@Nullable BinaryRowMessage binaryRowMessage);

    @Nullable BinaryRowMessage binaryRowMessage();

    TimedBinaryRowMessageBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    TimedBinaryRowMessage build();
}
