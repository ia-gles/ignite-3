package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class HandshakeRejectedMessageSerializationFactory implements MessageSerializationFactory<HandshakeRejectedMessage> {
    private final NetworkMessagesFactory messageFactory;

    public HandshakeRejectedMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HandshakeRejectedMessage> createDeserializer() {
        return new HandshakeRejectedMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HandshakeRejectedMessage> createSerializer() {
        return HandshakeRejectedMessageSerializer.INSTANCE;
    }
}
