package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobStateResponseDeserializer implements MessageDeserializer<JobStateResponse> {
    private final JobStateResponseBuilder msg;

    JobStateResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobStateResponse();
    }

    @Override
    public Class<JobStateResponse> klass() {
        return JobStateResponse.class;
    }

    @Override
    public JobStateResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("stateByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.stateByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                byte[] tmp = reader.readByteArray("throwableByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.throwableByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(JobStateResponse.class);
    }
}
