package org.apache.ignite.internal.replicator.message;

import org.apache.ignite.internal.replicator.command.SafeTimeSyncCommandBuilder;
import org.apache.ignite.internal.replicator.command.SafeTimeSyncCommandImpl;

public class ReplicaMessagesFactory {
    public AwaitReplicaResponseBuilder awaitReplicaResponse() {
        return AwaitReplicaResponseImpl.builder();
    }

    public AwaitReplicaRequestBuilder awaitReplicaRequest() {
        return AwaitReplicaRequestImpl.builder();
    }

    public SafeTimeSyncCommandBuilder safeTimeSyncCommand() {
        return SafeTimeSyncCommandImpl.builder();
    }

    public ReplicaResponseBuilder replicaResponse() {
        return ReplicaResponseImpl.builder();
    }

    public PrimaryReplicaChangeCommandBuilder primaryReplicaChangeCommand() {
        return PrimaryReplicaChangeCommandImpl.builder();
    }

    public ReplicaSafeTimeSyncRequestBuilder replicaSafeTimeSyncRequest() {
        return ReplicaSafeTimeSyncRequestImpl.builder();
    }

    public TablePartitionIdMessageBuilder tablePartitionIdMessage() {
        return TablePartitionIdMessageImpl.builder();
    }

    public ErrorTimestampAwareReplicaResponseBuilder errorTimestampAwareReplicaResponse() {
        return ErrorTimestampAwareReplicaResponseImpl.builder();
    }

    public ZonePartitionIdMessageBuilder zonePartitionIdMessage() {
        return ZonePartitionIdMessageImpl.builder();
    }

    public ErrorReplicaResponseBuilder errorReplicaResponse() {
        return ErrorReplicaResponseImpl.builder();
    }

    public TimestampAwareReplicaResponseBuilder timestampAwareReplicaResponse() {
        return TimestampAwareReplicaResponseImpl.builder();
    }
}
