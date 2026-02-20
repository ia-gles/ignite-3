package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class InitErrorMessageSerializer implements MessageSerializer<InitErrorMessage> {
    public static final InitErrorMessageSerializer INSTANCE;

    static {
        INSTANCE = new InitErrorMessageSerializer();
    }

    private InitErrorMessageSerializer() {
    }

    @Override
    public boolean writeMessage(InitErrorMessage msg, MessageWriter writer) throws
            MessageMappingException {
        InitErrorMessageImpl message = (InitErrorMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("cause", message.cause());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoolean("shouldCancel", message.shouldCancel());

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
