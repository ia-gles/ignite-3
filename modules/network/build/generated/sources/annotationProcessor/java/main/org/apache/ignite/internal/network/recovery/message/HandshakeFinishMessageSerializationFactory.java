package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class HandshakeFinishMessageSerializationFactory implements MessageSerializationFactory<HandshakeFinishMessage> {
    private final NetworkMessagesFactory messageFactory;

    public HandshakeFinishMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HandshakeFinishMessage> createDeserializer() {
        return new HandshakeFinishMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HandshakeFinishMessage> createSerializer() {
        return HandshakeFinishMessageSerializer.INSTANCE;
    }
}
