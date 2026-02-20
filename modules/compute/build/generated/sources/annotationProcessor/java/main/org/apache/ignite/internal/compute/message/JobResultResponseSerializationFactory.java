package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobResultResponseSerializationFactory implements MessageSerializationFactory<JobResultResponse> {
    private final ComputeMessagesFactory messageFactory;

    public JobResultResponseSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobResultResponse> createDeserializer() {
        return new JobResultResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobResultResponse> createSerializer() {
        return JobResultResponseSerializer.INSTANCE;
    }
}
