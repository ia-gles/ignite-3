package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetCommandSerializer implements MessageSerializer<GetCommand> {
    public static final GetCommandSerializer INSTANCE;

    static {
        INSTANCE = new GetCommandSerializer();
    }

    private GetCommandSerializer() {
    }

    @Override
    public boolean writeMessage(GetCommand msg, MessageWriter writer) throws
            MessageMappingException {
        GetCommandImpl message = (GetCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("key", message.key());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("revision", message.revision());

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
