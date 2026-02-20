package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxFinishResponseSerializationFactory implements MessageSerializationFactory<TxFinishResponse> {
    private final TxMessagesFactory messageFactory;

    public TxFinishResponseSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxFinishResponse> createDeserializer() {
        return new TxFinishResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxFinishResponse> createSerializer() {
        return TxFinishResponseSerializer.INSTANCE;
    }
}
