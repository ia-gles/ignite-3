package org.apache.ignite.raft.jraft.rpc;

public interface ReadIndexResponseBuilder {
    ReadIndexResponseBuilder index(long index);

    long index();

    ReadIndexResponseBuilder success(boolean success);

    boolean success();

    RpcRequests.ReadIndexResponse build();
}
