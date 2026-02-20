package org.apache.ignite.raft.jraft.rpc;

public interface TimeoutNowResponseBuilder {
    TimeoutNowResponseBuilder success(boolean success);

    boolean success();

    TimeoutNowResponseBuilder term(long term);

    long term();

    RpcRequests.TimeoutNowResponse build();
}
