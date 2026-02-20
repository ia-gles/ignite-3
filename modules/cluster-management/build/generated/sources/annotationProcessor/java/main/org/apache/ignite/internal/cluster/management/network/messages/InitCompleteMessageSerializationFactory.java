package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InitCompleteMessageSerializationFactory implements MessageSerializationFactory<InitCompleteMessage> {
    private final CmgMessagesFactory messageFactory;

    public InitCompleteMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InitCompleteMessage> createDeserializer() {
        return new InitCompleteMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InitCompleteMessage> createSerializer() {
        return InitCompleteMessageSerializer.INSTANCE;
    }
}
