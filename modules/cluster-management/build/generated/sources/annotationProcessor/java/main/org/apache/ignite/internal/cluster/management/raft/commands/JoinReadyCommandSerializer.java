package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JoinReadyCommandSerializer implements MessageSerializer<JoinReadyCommand> {
    public static final JoinReadyCommandSerializer INSTANCE;

    static {
        INSTANCE = new JoinReadyCommandSerializer();
    }

    private JoinReadyCommandSerializer() {
    }

    @Override
    public boolean writeMessage(JoinReadyCommand msg, MessageWriter writer) throws
            MessageMappingException {
        JoinReadyCommandImpl message = (JoinReadyCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("node", message.node());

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
