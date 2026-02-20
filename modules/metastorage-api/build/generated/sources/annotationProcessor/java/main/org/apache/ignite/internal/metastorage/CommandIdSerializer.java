package org.apache.ignite.internal.metastorage;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CommandIdSerializer implements MessageSerializer<CommandId> {
    public static final CommandIdSerializer INSTANCE;

    static {
        INSTANCE = new CommandIdSerializer();
    }

    private CommandIdSerializer() {
    }

    @Override
    public boolean writeMessage(CommandId msg, MessageWriter writer) throws
            MessageMappingException {
        CommandIdImpl message = (CommandIdImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("counter", message.counter());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeUuid("nodeId", message.nodeId());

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
