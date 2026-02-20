package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobStatesResponseDeserializer implements MessageDeserializer<JobStatesResponse> {
    private final JobStatesResponseBuilder msg;

    JobStatesResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobStatesResponse();
    }

    @Override
    public Class<JobStatesResponse> klass() {
        return JobStatesResponse.class;
    }

    @Override
    public JobStatesResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("statesByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.statesByteArray(tmp);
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

        return reader.afterMessageRead(JobStatesResponse.class);
    }
}
