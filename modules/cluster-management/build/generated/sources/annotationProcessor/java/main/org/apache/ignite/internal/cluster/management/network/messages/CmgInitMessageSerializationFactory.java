package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CmgInitMessageSerializationFactory implements MessageSerializationFactory<CmgInitMessage> {
    private final CmgMessagesFactory messageFactory;

    public CmgInitMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CmgInitMessage> createDeserializer() {
        return new CmgInitMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CmgInitMessage> createSerializer() {
        return CmgInitMessageSerializer.INSTANCE;
    }
}
