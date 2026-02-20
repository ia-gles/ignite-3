package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobChangePriorityRequestSerializer implements MessageSerializer<JobChangePriorityRequest> {
    public static final JobChangePriorityRequestSerializer INSTANCE;

    static {
        INSTANCE = new JobChangePriorityRequestSerializer();
    }

    private JobChangePriorityRequestSerializer() {
    }

    @Override
    public boolean writeMessage(JobChangePriorityRequest msg, MessageWriter writer) throws
            MessageMappingException {
        JobChangePriorityRequestImpl message = (JobChangePriorityRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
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
            case 1: {
                boolean written = writer.writeInt("priority", message.priority());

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
