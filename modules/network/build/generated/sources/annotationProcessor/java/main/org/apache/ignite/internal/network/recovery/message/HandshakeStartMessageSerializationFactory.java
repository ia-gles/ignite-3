package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class HandshakeStartMessageSerializationFactory implements MessageSerializationFactory<HandshakeStartMessage> {
    private final NetworkMessagesFactory messageFactory;

    public HandshakeStartMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HandshakeStartMessage> createDeserializer() {
        return new HandshakeStartMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HandshakeStartMessage> createSerializer() {
        return HandshakeStartMessageSerializer.INSTANCE;
    }
}
