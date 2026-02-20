package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface AddPeerRequestBuilder {
    AddPeerRequestBuilder groupId(String groupId);

    String groupId();

    AddPeerRequestBuilder leaderId(String leaderId);

    String leaderId();

    AddPeerRequestBuilder peerId(String peerId);

    String peerId();

    CliRequests.AddPeerRequest build();
}
