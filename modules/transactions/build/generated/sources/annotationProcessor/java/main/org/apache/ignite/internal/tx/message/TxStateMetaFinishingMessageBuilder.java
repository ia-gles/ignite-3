package org.apache.ignite.internal.tx.message;

import java.lang.Boolean;
import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tx.TxState;
import org.jetbrains.annotations.Nullable;

public interface TxStateMetaFinishingMessageBuilder {
    TxStateMetaFinishingMessageBuilder cleanupCompletionTimestamp(
            @Nullable Long cleanupCompletionTimestamp);

    @Nullable Long cleanupCompletionTimestamp();

    TxStateMetaFinishingMessageBuilder commitPartitionId(
            @Nullable ReplicationGroupIdMessage commitPartitionId);

    @Nullable ReplicationGroupIdMessage commitPartitionId();

    TxStateMetaFinishingMessageBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxStateMetaFinishingMessageBuilder initialVacuumObservationTimestamp(
            @Nullable Long initialVacuumObservationTimestamp);

    @Nullable Long initialVacuumObservationTimestamp();

    TxStateMetaFinishingMessageBuilder isFinishedDueToTimeout(
            @Nullable Boolean isFinishedDueToTimeout);

    @Nullable Boolean isFinishedDueToTimeout();

    TxStateMetaFinishingMessageBuilder txCoordinatorId(@Nullable UUID txCoordinatorId);

    @Nullable UUID txCoordinatorId();

    TxStateMetaFinishingMessageBuilder txState(TxState txState);

    TxState txState();

    TxStateMetaFinishingMessage build();
}
