package org.apache.ignite.internal.tx.message;

import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface CleanupReplicatedInfoMessageBuilder {
    CleanupReplicatedInfoMessageBuilder partitions(List<ReplicationGroupIdMessage> partitions);

    List<ReplicationGroupIdMessage> partitions();

    CleanupReplicatedInfoMessageBuilder txId(UUID txId);

    UUID txId();

    CleanupReplicatedInfoMessage build();
}
