package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ExecuteResponseSerializationFactory implements MessageSerializationFactory<ExecuteResponse> {
    private final ComputeMessagesFactory messageFactory;

    public ExecuteResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ExecuteResponse> createDeserializer() {
        return new ExecuteResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ExecuteResponse> createSerializer() {
        return ExecuteResponseSerializer.INSTANCE;
    }
}
