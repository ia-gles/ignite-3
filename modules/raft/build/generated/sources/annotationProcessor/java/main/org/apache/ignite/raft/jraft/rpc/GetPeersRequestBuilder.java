package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface GetPeersRequestBuilder {
    GetPeersRequestBuilder groupId(String groupId);

    String groupId();

    GetPeersRequestBuilder leaderId(@Nullable String leaderId);

    @Nullable String leaderId();

    GetPeersRequestBuilder onlyAlive(boolean onlyAlive);

    boolean onlyAlive();

    CliRequests.GetPeersRequest build();
}
