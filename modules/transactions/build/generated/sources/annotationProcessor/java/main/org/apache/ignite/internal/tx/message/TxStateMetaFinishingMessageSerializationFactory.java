package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateMetaFinishingMessageSerializationFactory implements MessageSerializationFactory<TxStateMetaFinishingMessage> {
    private final TxMessagesFactory messageFactory;

    public TxStateMetaFinishingMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateMetaFinishingMessage> createDeserializer() {
        return new TxStateMetaFinishingMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateMetaFinishingMessage> createSerializer() {
        return TxStateMetaFinishingMessageSerializer.INSTANCE;
    }
}
