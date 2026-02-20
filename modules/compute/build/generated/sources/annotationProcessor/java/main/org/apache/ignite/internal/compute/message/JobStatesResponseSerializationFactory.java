package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobStatesResponseSerializationFactory implements MessageSerializationFactory<JobStatesResponse> {
    private final ComputeMessagesFactory messageFactory;

    public JobStatesResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobStatesResponse> createDeserializer() {
        return new JobStatesResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobStatesResponse> createSerializer() {
        return JobStatesResponseSerializer.INSTANCE;
    }
}
