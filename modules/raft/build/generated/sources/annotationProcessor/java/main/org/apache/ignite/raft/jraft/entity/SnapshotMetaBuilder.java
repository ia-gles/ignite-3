package org.apache.ignite.raft.jraft.entity;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface SnapshotMetaBuilder {
    SnapshotMetaBuilder cfgIndex(long cfgIndex);

    long cfgIndex();

    SnapshotMetaBuilder cfgTerm(long cfgTerm);

    long cfgTerm();

    SnapshotMetaBuilder lastIncludedIndex(long lastIncludedIndex);

    long lastIncludedIndex();

    SnapshotMetaBuilder lastIncludedTerm(long lastIncludedTerm);

    long lastIncludedTerm();

    SnapshotMetaBuilder learnersList(@Nullable Collection<String> learnersList);

    @Nullable Collection<String> learnersList();

    SnapshotMetaBuilder oldLearnersList(@Nullable Collection<String> oldLearnersList);

    @Nullable Collection<String> oldLearnersList();

    SnapshotMetaBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    SnapshotMetaBuilder peersList(@Nullable Collection<String> peersList);

    @Nullable Collection<String> peersList();

    RaftOutter.SnapshotMeta build();
}
