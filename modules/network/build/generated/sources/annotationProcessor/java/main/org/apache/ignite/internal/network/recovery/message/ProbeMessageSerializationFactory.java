package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ProbeMessageSerializationFactory implements MessageSerializationFactory<ProbeMessage> {
    private final NetworkMessagesFactory messageFactory;

    public ProbeMessageSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ProbeMessage> createDeserializer() {
        return new ProbeMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ProbeMessage> createSerializer() {
        return ProbeMessageSerializer.INSTANCE;
    }
}
