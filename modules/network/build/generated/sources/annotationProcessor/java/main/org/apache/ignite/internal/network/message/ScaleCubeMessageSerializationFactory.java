package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ScaleCubeMessageSerializationFactory implements MessageSerializationFactory<ScaleCubeMessage> {
    private final NetworkMessagesFactory messageFactory;

    public ScaleCubeMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ScaleCubeMessage> createDeserializer() {
        return new ScaleCubeMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ScaleCubeMessage> createSerializer() {
        return ScaleCubeMessageSerializer.INSTANCE;
    }
}
