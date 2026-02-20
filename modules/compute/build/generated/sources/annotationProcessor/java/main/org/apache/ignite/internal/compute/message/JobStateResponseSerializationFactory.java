package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobStateResponseSerializationFactory implements MessageSerializationFactory<JobStateResponse> {
    private final ComputeMessagesFactory messageFactory;

    public JobStateResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobStateResponse> createDeserializer() {
        return new JobStateResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobStateResponse> createSerializer() {
        return JobStateResponseSerializer.INSTANCE;
    }
}
