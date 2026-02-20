package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;

public interface ChangePeersAndLearnersAsyncResponseBuilder {
    ChangePeersAndLearnersAsyncResponseBuilder newLearnersList(Collection<String> newLearnersList);

    Collection<String> newLearnersList();

    ChangePeersAndLearnersAsyncResponseBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    ChangePeersAndLearnersAsyncResponseBuilder oldLearnersList(Collection<String> oldLearnersList);

    Collection<String> oldLearnersList();

    ChangePeersAndLearnersAsyncResponseBuilder oldPeersList(Collection<String> oldPeersList);

    Collection<String> oldPeersList();

    CliRequests.ChangePeersAndLearnersAsyncResponse build();
}
