package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.raft.jraft.entity.RaftOutter;
import org.jetbrains.annotations.Nullable;

public interface AppendEntriesRequestBuilder {
    AppendEntriesRequestBuilder committedIndex(long committedIndex);

    long committedIndex();

    AppendEntriesRequestBuilder data(@Nullable ByteBuffer data);

    @Nullable ByteBuffer data();

    AppendEntriesRequestBuilder entriesList(@Nullable Collection<RaftOutter.EntryMeta> entriesList);

    @Nullable Collection<RaftOutter.EntryMeta> entriesList();

    AppendEntriesRequestBuilder groupId(String groupId);

    String groupId();

    AppendEntriesRequestBuilder peerId(String peerId);

    String peerId();

    AppendEntriesRequestBuilder prevLogIndex(long prevLogIndex);

    long prevLogIndex();

    AppendEntriesRequestBuilder prevLogTerm(long prevLogTerm);

    long prevLogTerm();

    AppendEntriesRequestBuilder serverId(String serverId);

    String serverId();

    AppendEntriesRequestBuilder term(long term);

    long term();

    AppendEntriesRequestBuilder timestamp(@Nullable HybridTimestamp timestamp);

    @Nullable HybridTimestamp timestamp();

    RpcRequests.AppendEntriesRequest build();
}
