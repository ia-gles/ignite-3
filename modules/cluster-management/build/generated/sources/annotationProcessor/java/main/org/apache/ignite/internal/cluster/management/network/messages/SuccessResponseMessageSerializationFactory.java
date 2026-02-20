package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class SuccessResponseMessageSerializationFactory implements MessageSerializationFactory<SuccessResponseMessage> {
    private final CmgMessagesFactory messageFactory;

    public SuccessResponseMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SuccessResponseMessage> createDeserializer() {
        return new SuccessResponseMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SuccessResponseMessage> createSerializer() {
        return SuccessResponseMessageSerializer.INSTANCE;
    }
}
