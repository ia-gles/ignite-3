package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface ChangePeersAndLearnersResponseBuilder {
    ChangePeersAndLearnersResponseBuilder newLearnersList(Collection<String> newLearnersList);

    Collection<String> newLearnersList();

    ChangePeersAndLearnersResponseBuilder newPeersList(Collection<String> newPeersList);

    Collection<String> newPeersList();

    ChangePeersAndLearnersResponseBuilder oldLearnersList(
            @Nullable Collection<String> oldLearnersList);

    @Nullable Collection<String> oldLearnersList();

    ChangePeersAndLearnersResponseBuilder oldPeersList(@Nullable Collection<String> oldPeersList);

    @Nullable Collection<String> oldPeersList();

    CliRequests.ChangePeersAndLearnersResponse build();
}
