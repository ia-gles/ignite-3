package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;

public interface AddLearnersRequestBuilder {
    AddLearnersRequestBuilder groupId(String groupId);

    String groupId();

    AddLearnersRequestBuilder leaderId(String leaderId);

    String leaderId();

    AddLearnersRequestBuilder learnersList(Collection<String> learnersList);

    Collection<String> learnersList();

    CliRequests.AddLearnersRequest build();
}
