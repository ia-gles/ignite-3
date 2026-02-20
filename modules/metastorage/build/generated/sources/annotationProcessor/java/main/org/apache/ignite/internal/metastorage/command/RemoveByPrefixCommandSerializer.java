package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class RemoveByPrefixCommandSerializer implements MessageSerializer<RemoveByPrefixCommand> {
    public static final RemoveByPrefixCommandSerializer INSTANCE;

    static {
        INSTANCE = new RemoveByPrefixCommandSerializer();
    }

    private RemoveByPrefixCommandSerializer() {
    }

    @Override
    public boolean writeMessage(RemoveByPrefixCommand msg, MessageWriter writer) throws
            MessageMappingException {
        RemoveByPrefixCommandImpl message = (RemoveByPrefixCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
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
                boolean written = writer.writeByteBuffer("prefix", message.prefix());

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
        }

        return true;
    }
}
