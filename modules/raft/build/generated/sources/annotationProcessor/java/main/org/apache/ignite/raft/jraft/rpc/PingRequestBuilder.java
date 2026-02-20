package org.apache.ignite.raft.jraft.rpc;

public interface PingRequestBuilder {
    PingRequestBuilder sendTimestamp(long sendTimestamp);

    long sendTimestamp();

    RpcRequests.PingRequest build();
}
