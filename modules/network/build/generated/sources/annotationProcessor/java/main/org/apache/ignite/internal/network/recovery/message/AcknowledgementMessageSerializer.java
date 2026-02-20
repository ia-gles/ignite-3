package org.apache.ignite.internal.network.recovery.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class AcknowledgementMessageSerializer implements MessageSerializer<AcknowledgementMessage> {
    public static final AcknowledgementMessageSerializer INSTANCE;

    static {
        INSTANCE = new AcknowledgementMessageSerializer();
    }

    private AcknowledgementMessageSerializer() {
    }

    @Override
    public boolean writeMessage(AcknowledgementMessage msg, MessageWriter writer) throws
            MessageMappingException {
        AcknowledgementMessageImpl message = (AcknowledgementMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("receivedMessages", message.receivedMessages());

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
