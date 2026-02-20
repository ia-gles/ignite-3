package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetChecksumCommandSerializer implements MessageSerializer<GetChecksumCommand> {
    public static final GetChecksumCommandSerializer INSTANCE;

    static {
        INSTANCE = new GetChecksumCommandSerializer();
    }

    private GetChecksumCommandSerializer() {
    }

    @Override
    public boolean writeMessage(GetChecksumCommand msg, MessageWriter writer) throws
            MessageMappingException {
        GetChecksumCommandImpl message = (GetChecksumCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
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
