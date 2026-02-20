package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;

public interface RemovePeerRequestBuilder {
    RemovePeerRequestBuilder groupId(String groupId);

    String groupId();

    RemovePeerRequestBuilder leaderId(String leaderId);

    String leaderId();

    RemovePeerRequestBuilder peerId(String peerId);

    String peerId();

    CliRequests.RemovePeerRequest build();
}
