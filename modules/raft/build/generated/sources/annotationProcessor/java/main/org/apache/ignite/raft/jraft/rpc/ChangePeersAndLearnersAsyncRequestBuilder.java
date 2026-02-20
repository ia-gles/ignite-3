package org.apache.ignite.raft.jraft.rpc;

import java.lang.Long;
import java.lang.String;
import java.util.Collection;

public interface ChangePeersAndLearnersAsyncRequestBuilder {
    ChangePeersAndLearnersAsyncRequestBuilder groupId(String groupId);

    String groupId();

    ChangePeersAndLearnersAsyncRequestBuilder leaderId(String leaderId);

    String leaderId();

    ChangePeersAndLearnersAsyncRequestBuilder newLearnersList(Collection<String> newLearnersList);

    Collection<String> newLearnersList();

    ChangePeersAndLearnersAsyncRequestBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    ChangePeersAndLearnersAsyncRequestBuilder term(Long term);

    Long term();

    CliRequests.ChangePeersAndLearnersAsyncRequest build();
}
