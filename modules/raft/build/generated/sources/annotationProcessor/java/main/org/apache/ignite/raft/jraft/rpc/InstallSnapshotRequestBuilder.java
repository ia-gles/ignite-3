package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.apache.ignite.raft.jraft.entity.RaftOutter;

public interface InstallSnapshotRequestBuilder {
    InstallSnapshotRequestBuilder groupId(String groupId);

    String groupId();

    InstallSnapshotRequestBuilder meta(RaftOutter.SnapshotMeta meta);

    RaftOutter.SnapshotMeta meta();

    InstallSnapshotRequestBuilder peerId(String peerId);

    String peerId();

    InstallSnapshotRequestBuilder serverId(String serverId);

    String serverId();

    InstallSnapshotRequestBuilder term(long term);

    long term();

    InstallSnapshotRequestBuilder uri(String uri);

    String uri();

    RpcRequests.InstallSnapshotRequest build();
}
