package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobCancelRequestSerializationFactory implements MessageSerializationFactory<JobCancelRequest> {
    private final ComputeMessagesFactory messageFactory;

    public JobCancelRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobCancelRequest> createDeserializer() {
        return new JobCancelRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobCancelRequest> createSerializer() {
        return JobCancelRequestSerializer.INSTANCE;
    }
}
