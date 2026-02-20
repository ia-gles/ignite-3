package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobStateRequestDeserializer implements MessageDeserializer<JobStateRequest> {
    private final JobStateRequestBuilder msg;

    JobStateRequestDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobStateRequest();
    }

    @Override
    public Class<JobStateRequest> klass() {
        return JobStateRequest.class;
    }

    @Override
    public JobStateRequest getMessage() {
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
        }

        return reader.afterMessageRead(JobStateRequest.class);
    }
}
