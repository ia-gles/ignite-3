package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HandshakeStartMessageSerializer implements MessageSerializer<HandshakeStartMessage> {
    public static final HandshakeStartMessageSerializer INSTANCE;

    static {
        INSTANCE = new HandshakeStartMessageSerializer();
    }

    private HandshakeStartMessageSerializer() {
    }

    @Override
    public boolean writeMessage(HandshakeStartMessage msg, MessageWriter writer) throws
            MessageMappingException {
        HandshakeStartMessageImpl message = (HandshakeStartMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("productName", message.productName());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("productVersion", message.productVersion());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeUuid("serverClusterId", message.serverClusterId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeMessage("serverNode", message.serverNode());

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
