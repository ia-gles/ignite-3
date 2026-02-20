package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobStateRequestSerializationFactory implements MessageSerializationFactory<JobStateRequest> {
    private final ComputeMessagesFactory messageFactory;

    public JobStateRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobStateRequest> createDeserializer() {
        return new JobStateRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobStateRequest> createSerializer() {
        return JobStateRequestSerializer.INSTANCE;
    }
}
