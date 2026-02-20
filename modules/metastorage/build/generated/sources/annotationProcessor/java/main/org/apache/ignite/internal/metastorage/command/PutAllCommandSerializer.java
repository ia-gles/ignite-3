package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class PutAllCommandSerializer implements MessageSerializer<PutAllCommand> {
    public static final PutAllCommandSerializer INSTANCE;

    static {
        INSTANCE = new PutAllCommandSerializer();
    }

    private PutAllCommandSerializer() {
    }

    @Override
    public boolean writeMessage(PutAllCommand msg, MessageWriter writer) throws
            MessageMappingException {
        PutAllCommandImpl message = (PutAllCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeList("keys", message.keys(), MessageCollectionItemType.BYTE_BUFFER);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeHybridTimestamp("safeTime", message.safeTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeList("values", message.values(), MessageCollectionItemType.BYTE_BUFFER);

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
