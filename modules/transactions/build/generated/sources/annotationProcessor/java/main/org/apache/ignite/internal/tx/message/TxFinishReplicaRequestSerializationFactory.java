package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxFinishReplicaRequestSerializationFactory implements MessageSerializationFactory<TxFinishReplicaRequest> {
    private final TxMessagesFactory messageFactory;

    public TxFinishReplicaRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxFinishReplicaRequest> createDeserializer() {
        return new TxFinishReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxFinishReplicaRequest> createSerializer() {
        return TxFinishReplicaRequestSerializer.INSTANCE;
    }
}
