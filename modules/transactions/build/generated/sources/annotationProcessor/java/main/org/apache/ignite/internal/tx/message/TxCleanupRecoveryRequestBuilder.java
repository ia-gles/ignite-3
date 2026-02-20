package org.apache.ignite.internal.tx.message;

import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface TxCleanupRecoveryRequestBuilder {
    TxCleanupRecoveryRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    TxCleanupRecoveryRequest build();
}
