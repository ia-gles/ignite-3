package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobCancelRequestDeserializer implements MessageDeserializer<JobCancelRequest> {
    private final JobCancelRequestBuilder msg;

    JobCancelRequestDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobCancelRequest();
    }

    @Override
    public Class<JobCancelRequest> klass() {
        return JobCancelRequest.class;
    }

    @Override
    public JobCancelRequest getMessage() {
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

        return reader.afterMessageRead(JobCancelRequest.class);
    }
}
