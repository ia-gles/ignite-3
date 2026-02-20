package org.apache.ignite.internal.compute.message;

import java.lang.Boolean;
import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class JobCancelResponseDeserializer implements MessageDeserializer<JobCancelResponse> {
    private final JobCancelResponseBuilder msg;

    JobCancelResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.jobCancelResponse();
    }

    @Override
    public Class<JobCancelResponse> klass() {
        return JobCancelResponse.class;
    }

    @Override
    public JobCancelResponse getMessage() {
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

        return reader.afterMessageRead(JobCancelResponse.class);
    }
}
