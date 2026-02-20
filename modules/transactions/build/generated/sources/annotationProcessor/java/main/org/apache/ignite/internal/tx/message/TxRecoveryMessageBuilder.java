package org.apache.ignite.internal.tx.message;

import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface TxRecoveryMessageBuilder {
    TxRecoveryMessageBuilder enlistmentConsistencyToken(Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    TxRecoveryMessageBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    TxRecoveryMessageBuilder txId(UUID txId);

    UUID txId();

    TxRecoveryMessage build();
}
