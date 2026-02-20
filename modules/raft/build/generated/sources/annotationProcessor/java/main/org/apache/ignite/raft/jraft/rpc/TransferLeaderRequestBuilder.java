package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface TransferLeaderRequestBuilder {
    TransferLeaderRequestBuilder groupId(String groupId);

    String groupId();

    TransferLeaderRequestBuilder leaderId(String leaderId);

    String leaderId();

    TransferLeaderRequestBuilder peerId(String peerId);

    String peerId();

    CliRequests.TransferLeaderRequest build();
}
