package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class AcknowledgementMessageSerializationFactory implements MessageSerializationFactory<AcknowledgementMessage> {
    private final NetworkMessagesFactory messageFactory;

    public AcknowledgementMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<AcknowledgementMessage> createDeserializer() {
        return new AcknowledgementMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<AcknowledgementMessage> createSerializer() {
        return AcknowledgementMessageSerializer.INSTANCE;
    }
}
