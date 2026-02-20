package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class FinishedTransactionsBatchMessageSerializationFactory implements MessageSerializationFactory<FinishedTransactionsBatchMessage> {
    private final TxMessagesFactory messageFactory;

    public FinishedTransactionsBatchMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<FinishedTransactionsBatchMessage> createDeserializer() {
        return new FinishedTransactionsBatchMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<FinishedTransactionsBatchMessage> createSerializer() {
        return FinishedTransactionsBatchMessageSerializer.INSTANCE;
    }
}
