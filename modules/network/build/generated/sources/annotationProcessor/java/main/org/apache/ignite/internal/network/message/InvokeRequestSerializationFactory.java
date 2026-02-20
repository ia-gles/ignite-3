package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InvokeRequestSerializationFactory implements MessageSerializationFactory<InvokeRequest> {
    private final NetworkMessagesFactory messageFactory;

    public InvokeRequestSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InvokeRequest> createDeserializer() {
        return new InvokeRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InvokeRequest> createSerializer() {
        return InvokeRequestSerializer.INSTANCE;
    }
}
