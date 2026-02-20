package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SuccessResponseMessageSerializer implements MessageSerializer<SuccessResponseMessage> {
    public static final SuccessResponseMessageSerializer INSTANCE;

    static {
        INSTANCE = new SuccessResponseMessageSerializer();
    }

    private SuccessResponseMessageSerializer() {
    }

    @Override
    public boolean writeMessage(SuccessResponseMessage msg, MessageWriter writer) throws
            MessageMappingException {
        SuccessResponseMessageImpl message = (SuccessResponseMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
