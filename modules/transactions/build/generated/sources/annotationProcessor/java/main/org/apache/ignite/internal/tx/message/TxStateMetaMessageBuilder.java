package org.apache.ignite.internal.tx.message;

import java.lang.Boolean;
import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tx.TxState;
import org.jetbrains.annotations.Nullable;

public interface TxStateMetaMessageBuilder {
    TxStateMetaMessageBuilder cleanupCompletionTimestamp(@Nullable Long cleanupCompletionTimestamp);

    @Nullable Long cleanupCompletionTimestamp();

    TxStateMetaMessageBuilder commitPartitionId(
            @Nullable ReplicationGroupIdMessage commitPartitionId);

    @Nullable ReplicationGroupIdMessage commitPartitionId();

    TxStateMetaMessageBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxStateMetaMessageBuilder initialVacuumObservationTimestamp(
            @Nullable Long initialVacuumObservationTimestamp);

    @Nullable Long initialVacuumObservationTimestamp();

    TxStateMetaMessageBuilder isFinishedDueToTimeout(@Nullable Boolean isFinishedDueToTimeout);

    @Nullable Boolean isFinishedDueToTimeout();

    TxStateMetaMessageBuilder txCoordinatorId(@Nullable UUID txCoordinatorId);

    @Nullable UUID txCoordinatorId();

    TxStateMetaMessageBuilder txState(TxState txState);

    TxState txState();

    TxStateMetaMessage build();
}
