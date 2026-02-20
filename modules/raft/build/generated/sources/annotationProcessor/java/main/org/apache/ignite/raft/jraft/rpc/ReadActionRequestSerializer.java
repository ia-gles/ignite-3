package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadActionRequestSerializer implements MessageSerializer<ReadActionRequest> {
    public static final ReadActionRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReadActionRequestSerializer();
    }

    private ReadActionRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ReadActionRequest msg, MessageWriter writer) throws
            MessageMappingException {
        ReadActionRequestImpl message = (ReadActionRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("command", message.command());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeBoolean("readOnlySafe", message.readOnlySafe());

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
