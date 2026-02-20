package org.apache.ignite.internal.tx.message;

public class TxMessagesFactory {
    public EnlistedPartitionGroupMessageBuilder enlistedPartitionGroupMessage() {
        return EnlistedPartitionGroupMessageImpl.builder();
    }

    public TableWriteIntentSwitchReplicaRequestBuilder tableWriteIntentSwitchReplicaRequest() {
        return TableWriteIntentSwitchReplicaRequestImpl.builder();
    }

    public FinishedTransactionsBatchMessageBuilder finishedTransactionsBatchMessage() {
        return FinishedTransactionsBatchMessageImpl.builder();
    }

    public WriteIntentSwitchReplicaRequestBuilder writeIntentSwitchReplicaRequest() {
        return WriteIntentSwitchReplicaRequestImpl.builder();
    }

    public TxStateMetaMessageBuilder txStateMetaMessage() {
        return TxStateMetaMessageImpl.builder();
    }

    public TxMetaMessageBuilder txMetaMessage() {
        return TxMetaMessageImpl.builder();
    }

    public TxStateMetaAbandonedMessageBuilder txStateMetaAbandonedMessage() {
        return TxStateMetaAbandonedMessageImpl.builder();
    }

    public CleanupReplicatedInfoMessageBuilder cleanupReplicatedInfoMessage() {
        return CleanupReplicatedInfoMessageImpl.builder();
    }

    public TxStateCommitPartitionRequestBuilder txStateCommitPartitionRequest() {
        return TxStateCommitPartitionRequestImpl.builder();
    }

    public TxStateResponseBuilder txStateResponse() {
        return TxStateResponseImpl.builder();
    }

    public TxStateMetaFinishingMessageBuilder txStateMetaFinishingMessage() {
        return TxStateMetaFinishingMessageImpl.builder();
    }

    public TxRecoveryMessageBuilder txRecoveryMessage() {
        return TxRecoveryMessageImpl.builder();
    }

    public TxCleanupRecoveryRequestBuilder txCleanupRecoveryRequest() {
        return TxCleanupRecoveryRequestImpl.builder();
    }

    public PartitionEnlistmentMessageBuilder partitionEnlistmentMessage() {
        return PartitionEnlistmentMessageImpl.builder();
    }

    public TxCleanupMessageBuilder txCleanupMessage() {
        return TxCleanupMessageImpl.builder();
    }

    public TxFinishResponseBuilder txFinishResponse() {
        return TxFinishResponseImpl.builder();
    }

    public TxStateCoordinatorRequestBuilder txStateCoordinatorRequest() {
        return TxStateCoordinatorRequestImpl.builder();
    }

    public TxCleanupMessageResponseBuilder txCleanupMessageResponse() {
        return TxCleanupMessageResponseImpl.builder();
    }

    public VacuumTxStateReplicaRequestBuilder vacuumTxStateReplicaRequest() {
        return VacuumTxStateReplicaRequestImpl.builder();
    }

    public TxFinishReplicaRequestBuilder txFinishReplicaRequest() {
        return TxFinishReplicaRequestImpl.builder();
    }

    public VacuumTxStatesCommandBuilder vacuumTxStatesCommand() {
        return VacuumTxStatesCommandImpl.builder();
    }

    public TxCleanupMessageErrorResponseBuilder txCleanupMessageErrorResponse() {
        return TxCleanupMessageErrorResponseImpl.builder();
    }
}
