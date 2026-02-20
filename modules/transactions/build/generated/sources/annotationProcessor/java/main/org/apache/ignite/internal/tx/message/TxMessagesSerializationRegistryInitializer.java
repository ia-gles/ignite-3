package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class TxMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new TxMessagesFactory();

        registry.registerFactory(EnlistedPartitionGroupMessageImpl.GROUP_TYPE, EnlistedPartitionGroupMessageImpl.TYPE, new EnlistedPartitionGroupMessageSerializationFactory(messageFactory));
        registry.registerFactory(TableWriteIntentSwitchReplicaRequestImpl.GROUP_TYPE, TableWriteIntentSwitchReplicaRequestImpl.TYPE, new TableWriteIntentSwitchReplicaRequestSerializationFactory(messageFactory));
        registry.registerFactory(FinishedTransactionsBatchMessageImpl.GROUP_TYPE, FinishedTransactionsBatchMessageImpl.TYPE, new FinishedTransactionsBatchMessageSerializationFactory(messageFactory));
        registry.registerFactory(WriteIntentSwitchReplicaRequestImpl.GROUP_TYPE, WriteIntentSwitchReplicaRequestImpl.TYPE, new WriteIntentSwitchReplicaRequestSerializationFactory(messageFactory));
        registry.registerFactory(TxStateMetaMessageImpl.GROUP_TYPE, TxStateMetaMessageImpl.TYPE, new TxStateMetaMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxMetaMessageImpl.GROUP_TYPE, TxMetaMessageImpl.TYPE, new TxMetaMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxStateMetaAbandonedMessageImpl.GROUP_TYPE, TxStateMetaAbandonedMessageImpl.TYPE, new TxStateMetaAbandonedMessageSerializationFactory(messageFactory));
        registry.registerFactory(CleanupReplicatedInfoMessageImpl.GROUP_TYPE, CleanupReplicatedInfoMessageImpl.TYPE, new CleanupReplicatedInfoMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxStateCommitPartitionRequestImpl.GROUP_TYPE, TxStateCommitPartitionRequestImpl.TYPE, new TxStateCommitPartitionRequestSerializationFactory(messageFactory));
        registry.registerFactory(TxStateResponseImpl.GROUP_TYPE, TxStateResponseImpl.TYPE, new TxStateResponseSerializationFactory(messageFactory));
        registry.registerFactory(TxStateMetaFinishingMessageImpl.GROUP_TYPE, TxStateMetaFinishingMessageImpl.TYPE, new TxStateMetaFinishingMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxRecoveryMessageImpl.GROUP_TYPE, TxRecoveryMessageImpl.TYPE, new TxRecoveryMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxCleanupRecoveryRequestImpl.GROUP_TYPE, TxCleanupRecoveryRequestImpl.TYPE, new TxCleanupRecoveryRequestSerializationFactory(messageFactory));
        registry.registerFactory(PartitionEnlistmentMessageImpl.GROUP_TYPE, PartitionEnlistmentMessageImpl.TYPE, new PartitionEnlistmentMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxCleanupMessageImpl.GROUP_TYPE, TxCleanupMessageImpl.TYPE, new TxCleanupMessageSerializationFactory(messageFactory));
        registry.registerFactory(TxFinishResponseImpl.GROUP_TYPE, TxFinishResponseImpl.TYPE, new TxFinishResponseSerializationFactory(messageFactory));
        registry.registerFactory(TxStateCoordinatorRequestImpl.GROUP_TYPE, TxStateCoordinatorRequestImpl.TYPE, new TxStateCoordinatorRequestSerializationFactory(messageFactory));
        registry.registerFactory(TxCleanupMessageResponseImpl.GROUP_TYPE, TxCleanupMessageResponseImpl.TYPE, new TxCleanupMessageResponseSerializationFactory(messageFactory));
        registry.registerFactory(VacuumTxStateReplicaRequestImpl.GROUP_TYPE, VacuumTxStateReplicaRequestImpl.TYPE, new VacuumTxStateReplicaRequestSerializationFactory(messageFactory));
        registry.registerFactory(TxFinishReplicaRequestImpl.GROUP_TYPE, TxFinishReplicaRequestImpl.TYPE, new TxFinishReplicaRequestSerializationFactory(messageFactory));
        registry.registerFactory(VacuumTxStatesCommandImpl.GROUP_TYPE, VacuumTxStatesCommandImpl.TYPE, new VacuumTxStatesCommandSerializationFactory(messageFactory));
        registry.registerFactory(TxCleanupMessageErrorResponseImpl.GROUP_TYPE, TxCleanupMessageErrorResponseImpl.TYPE, new TxCleanupMessageErrorResponseSerializationFactory(messageFactory));
    }
}
