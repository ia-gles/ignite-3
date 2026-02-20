package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetAllCommandSerializer implements MessageSerializer<GetAllCommand> {
    public static final GetAllCommandSerializer INSTANCE;

    static {
        INSTANCE = new GetAllCommandSerializer();
    }

    private GetAllCommandSerializer() {
    }

    @Override
    public boolean writeMessage(GetAllCommand msg, MessageWriter writer) throws
            MessageMappingException {
        GetAllCommandImpl message = (GetAllCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("keys", message.keys(), MessageCollectionItemType.BYTE_BUFFER);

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
