package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxCleanupMessageSerializationFactory implements MessageSerializationFactory<TxCleanupMessage> {
    private final TxMessagesFactory messageFactory;

    public TxCleanupMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxCleanupMessage> createDeserializer() {
        return new TxCleanupMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxCleanupMessage> createSerializer() {
        return TxCleanupMessageSerializer.INSTANCE;
    }
}
