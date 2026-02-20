package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobChangePriorityResponseSerializationFactory implements MessageSerializationFactory<JobChangePriorityResponse> {
    private final ComputeMessagesFactory messageFactory;

    public JobChangePriorityResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobChangePriorityResponse> createDeserializer() {
        return new JobChangePriorityResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobChangePriorityResponse> createSerializer() {
        return JobChangePriorityResponseSerializer.INSTANCE;
    }
}
