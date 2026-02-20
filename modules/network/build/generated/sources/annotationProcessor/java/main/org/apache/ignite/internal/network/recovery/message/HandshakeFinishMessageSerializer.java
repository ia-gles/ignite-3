package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HandshakeFinishMessageSerializer implements MessageSerializer<HandshakeFinishMessage> {
    public static final HandshakeFinishMessageSerializer INSTANCE;

    static {
        INSTANCE = new HandshakeFinishMessageSerializer();
    }

    private HandshakeFinishMessageSerializer() {
    }

    @Override
    public boolean writeMessage(HandshakeFinishMessage msg, MessageWriter writer) throws
            MessageMappingException {
        HandshakeFinishMessageImpl message = (HandshakeFinishMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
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
