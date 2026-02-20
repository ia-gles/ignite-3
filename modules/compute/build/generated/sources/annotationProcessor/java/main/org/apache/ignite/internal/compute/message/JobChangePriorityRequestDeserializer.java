package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobChangePriorityRequestDeserializer implements MessageDeserializer<JobChangePriorityRequest> {
    private final JobChangePriorityRequestBuilder msg;

    JobChangePriorityRequestDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobChangePriorityRequest();
    }

    @Override
    public Class<JobChangePriorityRequest> klass() {
        return JobChangePriorityRequest.class;
    }

    @Override
    public JobChangePriorityRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                UUID tmp = reader.readUuid("jobId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.jobId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("priority");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.priority(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(JobChangePriorityRequest.class);
    }
}
