package org.apache.ignite.internal.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class InvokeResponseSerializer implements MessageSerializer<InvokeResponse> {
    public static final InvokeResponseSerializer INSTANCE;

    static {
        INSTANCE = new InvokeResponseSerializer();
    }

    private InvokeResponseSerializer() {
    }

    @Override
    public boolean writeMessage(InvokeResponse msg, MessageWriter writer) throws
            MessageMappingException {
        InvokeResponseImpl message = (InvokeResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("correlationId", message.correlationId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("message", message.message());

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
