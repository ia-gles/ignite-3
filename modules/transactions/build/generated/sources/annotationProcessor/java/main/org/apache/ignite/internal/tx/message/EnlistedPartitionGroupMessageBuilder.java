package org.apache.ignite.internal.tx.message;

import java.lang.Integer;
import java.util.Set;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface EnlistedPartitionGroupMessageBuilder {
    EnlistedPartitionGroupMessageBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    EnlistedPartitionGroupMessageBuilder tableIds(Set<Integer> tableIds);

    Set<Integer> tableIds();

    EnlistedPartitionGroupMessage build();
}
