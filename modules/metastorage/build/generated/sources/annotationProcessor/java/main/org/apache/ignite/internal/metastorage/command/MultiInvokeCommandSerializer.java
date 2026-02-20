package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class MultiInvokeCommandSerializer implements MessageSerializer<MultiInvokeCommand> {
    public static final MultiInvokeCommandSerializer INSTANCE;

    static {
        INSTANCE = new MultiInvokeCommandSerializer();
    }

    private MultiInvokeCommandSerializer() {
    }

    @Override
    public boolean writeMessage(MultiInvokeCommand msg, MessageWriter writer) throws
            MessageMappingException {
        MultiInvokeCommandImpl message = (MultiInvokeCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("id", message.id());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("iif", message.iif());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeHybridTimestamp("initiatorTime", message.initiatorTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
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
