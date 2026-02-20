package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxCleanupRecoveryRequestSerializationFactory implements MessageSerializationFactory<TxCleanupRecoveryRequest> {
    private final TxMessagesFactory messageFactory;

    public TxCleanupRecoveryRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxCleanupRecoveryRequest> createDeserializer() {
        return new TxCleanupRecoveryRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxCleanupRecoveryRequest> createSerializer() {
        return TxCleanupRecoveryRequestSerializer.INSTANCE;
    }
}
