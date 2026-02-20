package org.apache.ignite.raft.jraft.entity;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface EntryMetaBuilder {
    EntryMetaBuilder checksum(long checksum);

    long checksum();

    EntryMetaBuilder dataLen(long dataLen);

    long dataLen();

    EntryMetaBuilder hasChecksum(boolean hasChecksum);

    boolean hasChecksum();

    EntryMetaBuilder learnersList(@Nullable Collection<String> learnersList);

    @Nullable Collection<String> learnersList();

    EntryMetaBuilder oldLearnersList(@Nullable Collection<String> oldLearnersList);

    @Nullable Collection<String> oldLearnersList();

    EntryMetaBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    EntryMetaBuilder peersList(@Nullable Collection<String> peersList);

    @Nullable Collection<String> peersList();

    EntryMetaBuilder term(long term);

    long term();

    EntryMetaBuilder type(EnumOutter.EntryType type);

    EnumOutter.EntryType type();

    RaftOutter.EntryMeta build();
}
