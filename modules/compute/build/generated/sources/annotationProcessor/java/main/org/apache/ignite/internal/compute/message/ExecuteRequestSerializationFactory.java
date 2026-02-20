package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ExecuteRequestSerializationFactory implements MessageSerializationFactory<ExecuteRequest> {
    private final ComputeMessagesFactory messageFactory;

    public ExecuteRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ExecuteRequest> createDeserializer() {
        return new ExecuteRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ExecuteRequest> createSerializer() {
        return ExecuteRequestSerializer.INSTANCE;
    }
}
