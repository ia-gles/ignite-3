package org.apache.ignite.raft.jraft.rpc;

public interface InstallSnapshotResponseBuilder {
    InstallSnapshotResponseBuilder success(boolean success);

    boolean success();

    InstallSnapshotResponseBuilder term(long term);

    long term();

    RpcRequests.InstallSnapshotResponse build();
}
