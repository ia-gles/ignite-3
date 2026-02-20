package org.apache.ignite.raft.jraft.rpc;

import org.apache.ignite.internal.replicator.ReplicationGroupId;

public interface SubscriptionLeaderChangeRequestBuilder {
    SubscriptionLeaderChangeRequestBuilder groupId(ReplicationGroupId groupId);

    ReplicationGroupId groupId();

    SubscriptionLeaderChangeRequestBuilder subscribe(boolean subscribe);

    boolean subscribe();

    SubscriptionLeaderChangeRequestBuilder groupIdByteArray(byte[] groupIdByteArray);

    byte[] groupIdByteArray();

    CliRequests.SubscriptionLeaderChangeRequest build();
}
