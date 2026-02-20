package org.apache.ignite.internal.replicator.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SafeTimeSyncCommandSerializer implements MessageSerializer<SafeTimeSyncCommand> {
    public static final SafeTimeSyncCommandSerializer INSTANCE;

    static {
        INSTANCE = new SafeTimeSyncCommandSerializer();
    }

    private SafeTimeSyncCommandSerializer() {
    }

    @Override
    public boolean writeMessage(SafeTimeSyncCommand msg, MessageWriter writer) throws
            MessageMappingException {
        SafeTimeSyncCommandImpl message = (SafeTimeSyncCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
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
        }

        return true;
    }
}
