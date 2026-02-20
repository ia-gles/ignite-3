package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HandshakeStartResponseMessageSerializer implements MessageSerializer<HandshakeStartResponseMessage> {
    public static final HandshakeStartResponseMessageSerializer INSTANCE;

    static {
        INSTANCE = new HandshakeStartResponseMessageSerializer();
    }

    private HandshakeStartResponseMessageSerializer() {
    }

    @Override
    public boolean writeMessage(HandshakeStartResponseMessage msg, MessageWriter writer) throws
            MessageMappingException {
        HandshakeStartResponseMessageImpl message = (HandshakeStartResponseMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("clientNode", message.clientNode());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeShort("connectionId", message.connectionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeLong("receivedCount", message.receivedCount());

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
