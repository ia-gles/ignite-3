package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HandshakeRejectedMessageSerializer implements MessageSerializer<HandshakeRejectedMessage> {
    public static final HandshakeRejectedMessageSerializer INSTANCE;

    static {
        INSTANCE = new HandshakeRejectedMessageSerializer();
    }

    private HandshakeRejectedMessageSerializer() {
    }

    @Override
    public boolean writeMessage(HandshakeRejectedMessage msg, MessageWriter writer) throws
            MessageMappingException {
        HandshakeRejectedMessageImpl message = (HandshakeRejectedMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("message", message.message());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("reasonString", message.reasonString());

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
