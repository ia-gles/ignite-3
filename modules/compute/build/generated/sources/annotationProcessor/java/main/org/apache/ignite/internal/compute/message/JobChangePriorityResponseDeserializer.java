package org.apache.ignite.internal.compute.message;

import java.lang.Boolean;
import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobChangePriorityResponseDeserializer implements MessageDeserializer<JobChangePriorityResponse> {
    private final JobChangePriorityResponseBuilder msg;

    JobChangePriorityResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobChangePriorityResponse();
    }

    @Override
    public Class<JobChangePriorityResponse> klass() {
        return JobChangePriorityResponse.class;
    }

    @Override
    public JobChangePriorityResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Boolean tmp = reader.readBoxedBoolean("result");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.result(tmp);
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

        return reader.afterMessageRead(JobChangePriorityResponse.class);
    }
}
