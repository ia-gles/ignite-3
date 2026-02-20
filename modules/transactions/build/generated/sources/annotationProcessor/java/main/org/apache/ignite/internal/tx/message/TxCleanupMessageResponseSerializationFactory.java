package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxCleanupMessageResponseSerializationFactory implements MessageSerializationFactory<TxCleanupMessageResponse> {
    private final TxMessagesFactory messageFactory;

    public TxCleanupMessageResponseSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxCleanupMessageResponse> createDeserializer() {
        return new TxCleanupMessageResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxCleanupMessageResponse> createSerializer() {
        return TxCleanupMessageResponseSerializer.INSTANCE;
    }
}
