package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobStateResponseSerializer implements MessageSerializer<JobStateResponse> {
    public static final JobStateResponseSerializer INSTANCE;

    static {
        INSTANCE = new JobStateResponseSerializer();
    }

    private JobStateResponseSerializer() {
    }

    @Override
    public boolean writeMessage(JobStateResponse msg, MessageWriter writer) throws
            MessageMappingException {
        JobStateResponseImpl message = (JobStateResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("stateByteArray", message.stateByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeByteArray("throwableByteArray", message.throwableByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
