package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobChangePriorityRequestSerializationFactory implements MessageSerializationFactory<JobChangePriorityRequest> {
    private final ComputeMessagesFactory messageFactory;

    public JobChangePriorityRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobChangePriorityRequest> createDeserializer() {
        return new JobChangePriorityRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobChangePriorityRequest> createSerializer() {
        return JobChangePriorityRequestSerializer.INSTANCE;
    }
}
