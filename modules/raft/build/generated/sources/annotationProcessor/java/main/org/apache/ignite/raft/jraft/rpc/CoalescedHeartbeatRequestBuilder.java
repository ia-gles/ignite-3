package org.apache.ignite.raft.jraft.rpc;

import java.util.Collection;

public interface CoalescedHeartbeatRequestBuilder {
    CoalescedHeartbeatRequestBuilder messages(
            Collection<RpcRequests.AppendEntriesRequest> messages);

    Collection<RpcRequests.AppendEntriesRequest> messages();

    RpcRequests.CoalescedHeartbeatRequest build();
}
