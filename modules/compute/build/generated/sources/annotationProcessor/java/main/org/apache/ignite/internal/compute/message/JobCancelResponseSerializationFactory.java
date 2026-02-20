package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobCancelResponseSerializationFactory implements MessageSerializationFactory<JobCancelResponse> {
    private final ComputeMessagesFactory messageFactory;

    public JobCancelResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobCancelResponse> createDeserializer() {
        return new JobCancelResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobCancelResponse> createSerializer() {
        return JobCancelResponseSerializer.INSTANCE;
    }
}
