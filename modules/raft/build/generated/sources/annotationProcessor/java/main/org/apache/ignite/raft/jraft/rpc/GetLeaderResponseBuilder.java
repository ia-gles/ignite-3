package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface GetLeaderResponseBuilder {
    GetLeaderResponseBuilder currentTerm(long currentTerm);

    long currentTerm();

    GetLeaderResponseBuilder leaderId(String leaderId);

    String leaderId();

    CliRequests.GetLeaderResponse build();
}
