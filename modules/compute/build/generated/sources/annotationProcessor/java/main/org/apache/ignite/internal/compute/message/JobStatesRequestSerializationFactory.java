package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobStatesRequestSerializationFactory implements MessageSerializationFactory<JobStatesRequest> {
    private final ComputeMessagesFactory messageFactory;

    public JobStatesRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobStatesRequest> createDeserializer() {
        return new JobStatesRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobStatesRequest> createSerializer() {
        return JobStatesRequestSerializer.INSTANCE;
    }
}
