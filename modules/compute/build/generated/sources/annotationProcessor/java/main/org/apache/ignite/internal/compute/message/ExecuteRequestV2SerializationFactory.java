package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ExecuteRequestV2SerializationFactory implements MessageSerializationFactory<ExecuteRequestV2> {
    private final ComputeMessagesFactory messageFactory;

    public ExecuteRequestV2SerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ExecuteRequestV2> createDeserializer() {
        return new ExecuteRequestV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ExecuteRequestV2> createSerializer() {
        return ExecuteRequestV2Serializer.INSTANCE;
    }
}
