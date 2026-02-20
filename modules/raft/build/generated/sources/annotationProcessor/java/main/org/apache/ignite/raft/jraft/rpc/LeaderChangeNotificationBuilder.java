package org.apache.ignite.raft.jraft.rpc;

import org.apache.ignite.internal.replicator.ReplicationGroupId;

public interface LeaderChangeNotificationBuilder {
    LeaderChangeNotificationBuilder groupId(ReplicationGroupId groupId);

    ReplicationGroupId groupId();

    LeaderChangeNotificationBuilder term(long term);

    long term();

    LeaderChangeNotificationBuilder groupIdByteArray(byte[] groupIdByteArray);

    byte[] groupIdByteArray();

    CliRequests.LeaderChangeNotification build();
}
