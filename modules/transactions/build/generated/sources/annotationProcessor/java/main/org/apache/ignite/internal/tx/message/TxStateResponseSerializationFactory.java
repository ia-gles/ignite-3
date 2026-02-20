package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateResponseSerializationFactory implements MessageSerializationFactory<TxStateResponse> {
    private final TxMessagesFactory messageFactory;

    public TxStateResponseSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateResponse> createDeserializer() {
        return new TxStateResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateResponse> createSerializer() {
        return TxStateResponseSerializer.INSTANCE;
    }
}
