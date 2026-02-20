package org.apache.ignite.internal.tx.message;

import java.lang.Long;
import java.util.Set;
import java.util.UUID;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

public interface VacuumTxStateReplicaRequestBuilder {
    VacuumTxStateReplicaRequestBuilder enlistmentConsistencyToken(Long enlistmentConsistencyToken);

    Long enlistmentConsistencyToken();

    VacuumTxStateReplicaRequestBuilder groupId(ReplicationGroupIdMessage groupId);

    ReplicationGroupIdMessage groupId();

    VacuumTxStateReplicaRequestBuilder transactionIds(Set<UUID> transactionIds);

    Set<UUID> transactionIds();

    VacuumTxStateReplicaRequest build();
}
