package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import java.util.Collection;

public interface ResetLearnersRequestBuilder {
    ResetLearnersRequestBuilder groupId(String groupId);

    String groupId();

    ResetLearnersRequestBuilder leaderId(String leaderId);

    String leaderId();

    ResetLearnersRequestBuilder learnersList(Collection<String> learnersList);

    Collection<String> learnersList();

    CliRequests.ResetLearnersRequest build();
}
