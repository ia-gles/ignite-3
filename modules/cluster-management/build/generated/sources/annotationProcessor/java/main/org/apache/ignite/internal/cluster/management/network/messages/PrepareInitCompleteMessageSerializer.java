package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class PrepareInitCompleteMessageSerializer implements MessageSerializer<PrepareInitCompleteMessage> {
    public static final PrepareInitCompleteMessageSerializer INSTANCE;

    static {
        INSTANCE = new PrepareInitCompleteMessageSerializer();
    }

    private PrepareInitCompleteMessageSerializer() {
    }

    @Override
    public boolean writeMessage(PrepareInitCompleteMessage msg, MessageWriter writer) throws
            MessageMappingException {
        PrepareInitCompleteMessageImpl message = (PrepareInitCompleteMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
