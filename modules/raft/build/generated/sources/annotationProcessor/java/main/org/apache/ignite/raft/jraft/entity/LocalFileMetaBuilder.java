package org.apache.ignite.raft.jraft.entity;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface LocalFileMetaBuilder {
    LocalFileMetaBuilder checksum(@Nullable String checksum);

    @Nullable String checksum();

    LocalFileMetaBuilder sourceNumber(int sourceNumber);

    int sourceNumber();

    LocalFileMetaBuilder userMeta(byte @Nullable [] userMeta);

    byte @Nullable [] userMeta();

    LocalFileMetaOutter.LocalFileMeta build();
}
