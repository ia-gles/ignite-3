package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InitErrorMessageSerializationFactory implements MessageSerializationFactory<InitErrorMessage> {
    private final CmgMessagesFactory messageFactory;

    public InitErrorMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InitErrorMessage> createDeserializer() {
        return new InitErrorMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InitErrorMessage> createSerializer() {
        return InitErrorMessageSerializer.INSTANCE;
    }
}
