package org.apache.ignite.internal.metastorage.command;

import java.nio.ByteBuffer;
import org.jetbrains.annotations.Nullable;

public interface GetPrefixCommandBuilder {
    GetPrefixCommandBuilder batchSize(int batchSize);

    int batchSize();

    GetPrefixCommandBuilder includeTombstones(boolean includeTombstones);

    boolean includeTombstones();

    GetPrefixCommandBuilder prefix(ByteBuffer prefix);

    ByteBuffer prefix();

    GetPrefixCommandBuilder previousKey(byte @Nullable [] previousKey);

    byte @Nullable [] previousKey();

    GetPrefixCommandBuilder revUpperBound(long revUpperBound);

    long revUpperBound();

    GetPrefixCommand build();
}
