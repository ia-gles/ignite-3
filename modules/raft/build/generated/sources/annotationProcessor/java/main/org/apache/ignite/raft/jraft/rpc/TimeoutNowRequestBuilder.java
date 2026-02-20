package org.apache.ignite.raft.jraft.rpc;

import java.lang.String;
import org.apache.ignite.internal.hlc.HybridTimestamp;

public interface TimeoutNowRequestBuilder {
    TimeoutNowRequestBuilder groupId(String groupId);

    String groupId();

    TimeoutNowRequestBuilder peerId(String peerId);

    String peerId();

    TimeoutNowRequestBuilder serverId(String serverId);

    String serverId();

    TimeoutNowRequestBuilder term(long term);

    long term();

    TimeoutNowRequestBuilder timestamp(HybridTimestamp timestamp);

    HybridTimestamp timestamp();

    RpcRequests.TimeoutNowRequest build();
}
