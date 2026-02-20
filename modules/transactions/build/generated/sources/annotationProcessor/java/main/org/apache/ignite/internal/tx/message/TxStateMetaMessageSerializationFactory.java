package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateMetaMessageSerializationFactory implements MessageSerializationFactory<TxStateMetaMessage> {
    private final TxMessagesFactory messageFactory;

    public TxStateMetaMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateMetaMessage> createDeserializer() {
        return new TxStateMetaMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateMetaMessage> createSerializer() {
        return TxStateMetaMessageSerializer.INSTANCE;
    }
}
