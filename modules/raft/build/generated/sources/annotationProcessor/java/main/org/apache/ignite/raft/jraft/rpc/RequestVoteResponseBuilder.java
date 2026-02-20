package org.apache.ignite.raft.jraft.rpc;

public interface RequestVoteResponseBuilder {
    RequestVoteResponseBuilder granted(boolean granted);

    boolean granted();

    RequestVoteResponseBuilder term(long term);

    long term();

    RpcRequests.RequestVoteResponse build();
}
