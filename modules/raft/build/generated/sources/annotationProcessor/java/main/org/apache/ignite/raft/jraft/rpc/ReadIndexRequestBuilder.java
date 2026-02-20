package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.nio.ByteBuffer;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface ReadIndexRequestBuilder {
    ReadIndexRequestBuilder entriesList(@Nullable List<ByteBuffer> entriesList);

    @Nullable List<ByteBuffer> entriesList();

    ReadIndexRequestBuilder groupId(String groupId);

    String groupId();

    ReadIndexRequestBuilder peerId(@Nullable String peerId);

    @Nullable String peerId();

    ReadIndexRequestBuilder serverId(@Nullable String serverId);

    @Nullable String serverId();

    RpcRequests.ReadIndexRequest build();
}
