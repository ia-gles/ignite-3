package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobResultResponseDeserializer implements MessageDeserializer<JobResultResponse> {
    private final JobResultResponseBuilder msg;

    JobResultResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobResultResponse();
    }

    @Override
    public Class<JobResultResponse> klass() {
        return JobResultResponse.class;
    }

    @Override
    public JobResultResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("resultByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.resultByteArray(tmp);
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

        return reader.afterMessageRead(JobResultResponse.class);
    }
}
