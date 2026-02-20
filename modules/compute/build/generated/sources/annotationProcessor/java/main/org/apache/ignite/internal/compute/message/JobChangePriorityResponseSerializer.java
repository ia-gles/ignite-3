package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobChangePriorityResponseSerializer implements MessageSerializer<JobChangePriorityResponse> {
    public static final JobChangePriorityResponseSerializer INSTANCE;

    static {
        INSTANCE = new JobChangePriorityResponseSerializer();
    }

    private JobChangePriorityResponseSerializer() {
    }

    @Override
    public boolean writeMessage(JobChangePriorityResponse msg, MessageWriter writer) throws
            MessageMappingException {
        JobChangePriorityResponseImpl message = (JobChangePriorityResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoxedBoolean("result", message.result());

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
