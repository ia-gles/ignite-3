package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobResultResponseSerializer implements MessageSerializer<JobResultResponse> {
    public static final JobResultResponseSerializer INSTANCE;

    static {
        INSTANCE = new JobResultResponseSerializer();
    }

    private JobResultResponseSerializer() {
    }

    @Override
    public boolean writeMessage(JobResultResponse msg, MessageWriter writer) throws
            MessageMappingException {
        JobResultResponseImpl message = (JobResultResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("resultByteArray", message.resultByteArray());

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
