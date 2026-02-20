package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class RefuseJoinMessageSerializer implements MessageSerializer<RefuseJoinMessage> {
    public static final RefuseJoinMessageSerializer INSTANCE;

    static {
        INSTANCE = new RefuseJoinMessageSerializer();
    }

    private RefuseJoinMessageSerializer() {
    }

    @Override
    public boolean writeMessage(RefuseJoinMessage msg, MessageWriter writer) throws
            MessageMappingException {
        RefuseJoinMessageImpl message = (RefuseJoinMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("reason", message.reason());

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
