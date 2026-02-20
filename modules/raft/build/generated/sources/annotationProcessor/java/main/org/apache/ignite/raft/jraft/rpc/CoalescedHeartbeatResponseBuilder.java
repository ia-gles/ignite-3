package org.apache.ignite.raft.jraft.rpc;

import java.util.Collection;

public interface CoalescedHeartbeatResponseBuilder {
    CoalescedHeartbeatResponseBuilder messages(Collection<Message> messages);

    Collection<Message> messages();

    RpcRequests.CoalescedHeartbeatResponse build();
}
