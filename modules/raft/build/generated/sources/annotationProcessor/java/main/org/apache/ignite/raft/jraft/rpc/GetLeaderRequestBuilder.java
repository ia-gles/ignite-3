package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.jetbrains.annotations.Nullable;

public interface GetLeaderRequestBuilder {
    GetLeaderRequestBuilder groupId(String groupId);

    String groupId();

    GetLeaderRequestBuilder peerId(@Nullable String peerId);

    @Nullable String peerId();

    CliRequests.GetLeaderRequest build();
}
