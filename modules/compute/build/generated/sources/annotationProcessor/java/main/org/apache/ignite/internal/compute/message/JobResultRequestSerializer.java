package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobResultRequestSerializer implements MessageSerializer<JobResultRequest> {
    public static final JobResultRequestSerializer INSTANCE;

    static {
        INSTANCE = new JobResultRequestSerializer();
    }

    private JobResultRequestSerializer() {
    }

    @Override
    public boolean writeMessage(JobResultRequest msg, MessageWriter writer) throws
            MessageMappingException {
        JobResultRequestImpl message = (JobResultRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeUuid("jobId", message.jobId());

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
