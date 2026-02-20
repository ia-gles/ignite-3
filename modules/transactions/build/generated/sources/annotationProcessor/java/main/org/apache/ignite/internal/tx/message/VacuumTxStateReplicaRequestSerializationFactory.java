package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class VacuumTxStateReplicaRequestSerializationFactory implements MessageSerializationFactory<VacuumTxStateReplicaRequest> {
    private final TxMessagesFactory messageFactory;

    public VacuumTxStateReplicaRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<VacuumTxStateReplicaRequest> createDeserializer() {
        return new VacuumTxStateReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<VacuumTxStateReplicaRequest> createSerializer() {
        return VacuumTxStateReplicaRequestSerializer.INSTANCE;
    }
}
