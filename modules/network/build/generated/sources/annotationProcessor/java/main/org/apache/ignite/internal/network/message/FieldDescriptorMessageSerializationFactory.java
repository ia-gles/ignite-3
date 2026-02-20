package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class FieldDescriptorMessageSerializationFactory implements MessageSerializationFactory<FieldDescriptorMessage> {
    private final NetworkMessagesFactory messageFactory;

    public FieldDescriptorMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<FieldDescriptorMessage> createDeserializer() {
        return new FieldDescriptorMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<FieldDescriptorMessage> createSerializer() {
        return FieldDescriptorMessageSerializer.INSTANCE;
    }
}
