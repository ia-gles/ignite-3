package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.NetworkMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InvokeResponseSerializationFactory implements MessageSerializationFactory<InvokeResponse> {
    private final NetworkMessagesFactory messageFactory;

    public InvokeResponseSerializationFactory(NetworkMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InvokeResponse> createDeserializer() {
        return new InvokeResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InvokeResponse> createSerializer() {
        return InvokeResponseSerializer.INSTANCE;
    }
}
