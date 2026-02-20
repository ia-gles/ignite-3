package org.apache.ignite.internal.tx.message;

import java.lang.Boolean;
import java.lang.Long;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;
import org.apache.ignite.internal.tx.TxState;
import org.jetbrains.annotations.Nullable;

public interface TxStateMetaAbandonedMessageBuilder {
    TxStateMetaAbandonedMessageBuilder cleanupCompletionTimestamp(
            @Nullable Long cleanupCompletionTimestamp);

    @Nullable Long cleanupCompletionTimestamp();

    TxStateMetaAbandonedMessageBuilder commitPartitionId(
            @Nullable ReplicationGroupIdMessage commitPartitionId);

    @Nullable ReplicationGroupIdMessage commitPartitionId();

    TxStateMetaAbandonedMessageBuilder commitTimestamp(@Nullable HybridTimestamp commitTimestamp);

    @Nullable HybridTimestamp commitTimestamp();

    TxStateMetaAbandonedMessageBuilder initialVacuumObservationTimestamp(
            @Nullable Long initialVacuumObservationTimestamp);

    @Nullable Long initialVacuumObservationTimestamp();

    TxStateMetaAbandonedMessageBuilder isFinishedDueToTimeout(
            @Nullable Boolean isFinishedDueToTimeout);

    @Nullable Boolean isFinishedDueToTimeout();

    TxStateMetaAbandonedMessageBuilder lastAbandonedMarkerTs(long lastAbandonedMarkerTs);

    long lastAbandonedMarkerTs();

    TxStateMetaAbandonedMessageBuilder txCoordinatorId(@Nullable UUID txCoordinatorId);

    @Nullable UUID txCoordinatorId();

    TxStateMetaAbandonedMessageBuilder txState(TxState txState);

    TxState txState();

    TxStateMetaAbandonedMessage build();
}
