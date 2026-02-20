package org.apache.ignite.raft.jraft.entity;

import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface LocalSnapshotPbMetaBuilder {
    LocalSnapshotPbMetaBuilder filesList(
            List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList);

    List<LocalStorageOutter.LocalSnapshotPbMeta.File> filesList();

    LocalSnapshotPbMetaBuilder meta(RaftOutter. @Nullable SnapshotMeta meta);

    RaftOutter. @Nullable SnapshotMeta meta();

    LocalStorageOutter.LocalSnapshotPbMeta build();
}
