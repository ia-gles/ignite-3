package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;

public interface RemoveLearnersRequestBuilder {
    RemoveLearnersRequestBuilder groupId(String groupId);

    String groupId();

    RemoveLearnersRequestBuilder leaderId(String leaderId);

    String leaderId();

    RemoveLearnersRequestBuilder learnersList(Collection<String> learnersList);

    Collection<String> learnersList();

    CliRequests.RemoveLearnersRequest build();
}
