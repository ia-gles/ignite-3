package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxMetaMessageSerializationFactory implements MessageSerializationFactory<TxMetaMessage> {
    private final TxMessagesFactory messageFactory;

    public TxMetaMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxMetaMessage> createDeserializer() {
        return new TxMetaMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxMetaMessage> createSerializer() {
        return TxMetaMessageSerializer.INSTANCE;
    }
}
