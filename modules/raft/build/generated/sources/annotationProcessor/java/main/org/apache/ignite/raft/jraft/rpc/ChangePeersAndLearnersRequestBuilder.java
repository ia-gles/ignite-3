package org.apache.ignite.raft.jraft.rpc;

import java.lang.Long;
import java.lang.String;
import java.util.Collection;

public interface ChangePeersAndLearnersRequestBuilder {
    ChangePeersAndLearnersRequestBuilder groupId(String groupId);

    String groupId();

    ChangePeersAndLearnersRequestBuilder leaderId(String leaderId);

    String leaderId();

    ChangePeersAndLearnersRequestBuilder newLearnersList(Collection<String> newLearnersList);

    Collection<String> newLearnersList();

    ChangePeersAndLearnersRequestBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    ChangePeersAndLearnersRequestBuilder term(Long term);

    Long term();

    CliRequests.ChangePeersAndLearnersRequest build();
}
