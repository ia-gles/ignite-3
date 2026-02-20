package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class WriteActionRequestSerializer implements MessageSerializer<WriteActionRequest> {
    public static final WriteActionRequestSerializer INSTANCE;

    static {
        INSTANCE = new WriteActionRequestSerializer();
    }

    private WriteActionRequestSerializer() {
    }

    @Override
    public boolean writeMessage(WriteActionRequest msg, MessageWriter writer) throws
            MessageMappingException {
        WriteActionRequestImpl message = (WriteActionRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("command", message.command());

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
        }

        return true;
    }
}
