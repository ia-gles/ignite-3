package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClassDescriptorMessageSerializationFactory implements MessageSerializationFactory<ClassDescriptorMessage> {
    private final NetworkMessagesFactory messageFactory;

    public ClassDescriptorMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClassDescriptorMessage> createDeserializer() {
        return new ClassDescriptorMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClassDescriptorMessage> createSerializer() {
        return ClassDescriptorMessageSerializer.INSTANCE;
    }
}
