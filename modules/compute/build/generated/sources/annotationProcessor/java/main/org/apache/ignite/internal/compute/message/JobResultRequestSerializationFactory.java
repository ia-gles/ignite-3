package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JobResultRequestSerializationFactory implements MessageSerializationFactory<JobResultRequest> {
    private final ComputeMessagesFactory messageFactory;

    public JobResultRequestSerializationFactory(ComputeMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JobResultRequest> createDeserializer() {
        return new JobResultRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JobResultRequest> createSerializer() {
        return JobResultRequestSerializer.INSTANCE;
    }
}
