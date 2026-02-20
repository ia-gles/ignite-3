package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClassDescriptorListMessageSerializationFactory implements MessageSerializationFactory<ClassDescriptorListMessage> {
    private final NetworkMessagesFactory messageFactory;

    public ClassDescriptorListMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClassDescriptorListMessage> createDeserializer() {
        return new ClassDescriptorListMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClassDescriptorListMessage> createSerializer() {
        return ClassDescriptorListMessageSerializer.INSTANCE;
    }
}
