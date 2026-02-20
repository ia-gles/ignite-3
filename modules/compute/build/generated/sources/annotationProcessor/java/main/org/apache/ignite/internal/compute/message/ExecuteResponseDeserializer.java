package org.apache.ignite.internal.compute.message;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.compute.ComputeMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class ExecuteResponseDeserializer implements MessageDeserializer<ExecuteResponse> {
    private final ExecuteResponseBuilder msg;

    ExecuteResponseDeserializer(ComputeMessagesFactory messageFactory) {
        this.msg = messageFactory.executeResponse();
    }

    @Override
    public Class<ExecuteResponse> klass() {
        return ExecuteResponse.class;
    }

    @Override
    public ExecuteResponse getMessage() {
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
                byte[] tmp = reader.readByteArray("throwableByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.throwableByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ExecuteResponse.class);
    }
}
