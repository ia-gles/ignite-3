package org.apache.ignite.raft.jraft.entity;

import java.lang.String;

public interface FileBuilder {
    FileBuilder meta(LocalFileMetaOutter.LocalFileMeta meta);

    LocalFileMetaOutter.LocalFileMeta meta();

    FileBuilder name(String name);

    String name();

    LocalStorageOutter.LocalSnapshotPbMeta.File build();
}
