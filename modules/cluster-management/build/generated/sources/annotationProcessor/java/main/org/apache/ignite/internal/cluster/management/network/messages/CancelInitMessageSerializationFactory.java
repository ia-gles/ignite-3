package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CancelInitMessageSerializationFactory implements MessageSerializationFactory<CancelInitMessage> {
    private final CmgMessagesFactory messageFactory;

    public CancelInitMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CancelInitMessage> createDeserializer() {
        return new CancelInitMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CancelInitMessage> createSerializer() {
        return CancelInitMessageSerializer.INSTANCE;
    }
}
