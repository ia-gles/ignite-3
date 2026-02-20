package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import org.jetbrains.annotations.Nullable;

public interface GetRangeCommandBuilder {
    GetRangeCommandBuilder batchSize(int batchSize);

    int batchSize();

    GetRangeCommandBuilder includeTombstones(boolean includeTombstones);

    boolean includeTombstones();

    GetRangeCommandBuilder keyFrom(ByteBuffer keyFrom);

    ByteBuffer keyFrom();

    GetRangeCommandBuilder keyTo(@Nullable ByteBuffer keyTo);

    @Nullable ByteBuffer keyTo();

    GetRangeCommandBuilder previousKey(byte @Nullable [] previousKey);

    byte @Nullable [] previousKey();

    GetRangeCommandBuilder revUpperBound(long revUpperBound);

    long revUpperBound();

    GetRangeCommand build();
}
