package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;

public interface GetPeersResponseBuilder {
    GetPeersResponseBuilder learnersList(Collection<String> learnersList);

    Collection<String> learnersList();

    GetPeersResponseBuilder peersList(Collection<String> peersList);

    Collection<String> peersList();

    CliRequests.GetPeersResponse build();
}
