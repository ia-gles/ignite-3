package org.apache.ignite.internal.compute.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JobStatesRequestSerializer implements MessageSerializer<JobStatesRequest> {
    public static final JobStatesRequestSerializer INSTANCE;

    static {
        INSTANCE = new JobStatesRequestSerializer();
    }

    private JobStatesRequestSerializer() {
    }

    @Override
    public boolean writeMessage(JobStatesRequest msg, MessageWriter writer) throws
            MessageMappingException {
        JobStatesRequestImpl message = (JobStatesRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
