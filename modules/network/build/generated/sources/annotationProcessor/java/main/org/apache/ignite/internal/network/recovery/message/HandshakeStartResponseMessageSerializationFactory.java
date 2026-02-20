package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class HandshakeStartResponseMessageSerializationFactory implements MessageSerializationFactory<HandshakeStartResponseMessage> {
    private final NetworkMessagesFactory messageFactory;

    public HandshakeStartResponseMessageSerializationFactory(
            NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HandshakeStartResponseMessage> createDeserializer() {
        return new HandshakeStartResponseMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HandshakeStartResponseMessage> createSerializer() {
        return HandshakeStartResponseMessageSerializer.INSTANCE;
    }
}
