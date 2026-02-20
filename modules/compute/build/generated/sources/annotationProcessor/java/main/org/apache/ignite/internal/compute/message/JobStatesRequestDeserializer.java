package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobStatesRequestDeserializer implements MessageDeserializer<JobStatesRequest> {
    private final JobStatesRequestBuilder msg;

    JobStatesRequestDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobStatesRequest();
    }

    @Override
    public Class<JobStatesRequest> klass() {
        return JobStatesRequest.class;
    }

    @Override
    public JobStatesRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(JobStatesRequest.class);
    }
}
