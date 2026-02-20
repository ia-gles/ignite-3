package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateMetaAbandonedMessageSerializationFactory implements MessageSerializationFactory<TxStateMetaAbandonedMessage> {
    private final TxMessagesFactory messageFactory;

    public TxStateMetaAbandonedMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateMetaAbandonedMessage> createDeserializer() {
        return new TxStateMetaAbandonedMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateMetaAbandonedMessage> createSerializer() {
        return TxStateMetaAbandonedMessageSerializer.INSTANCE;
    }
}
