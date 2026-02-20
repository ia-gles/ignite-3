package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface RequestVoteRequestBuilder {
    RequestVoteRequestBuilder groupId(String groupId);

    String groupId();

    RequestVoteRequestBuilder lastLogIndex(long lastLogIndex);

    long lastLogIndex();

    RequestVoteRequestBuilder lastLogTerm(long lastLogTerm);

    long lastLogTerm();

    RequestVoteRequestBuilder peerId(String peerId);

    String peerId();

    RequestVoteRequestBuilder preVote(boolean preVote);

    boolean preVote();

    RequestVoteRequestBuilder serverId(String serverId);

    String serverId();

    RequestVoteRequestBuilder term(long term);

    long term();

    RpcRequests.RequestVoteRequest build();
}
