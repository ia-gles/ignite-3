package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class JoinRequestCommandSerializer implements MessageSerializer<JoinRequestCommand> {
    public static final JoinRequestCommandSerializer INSTANCE;

    static {
        INSTANCE = new JoinRequestCommandSerializer();
    }

    private JoinRequestCommandSerializer() {
    }

    @Override
    public boolean writeMessage(JoinRequestCommand msg, MessageWriter writer) throws
            MessageMappingException {
        JoinRequestCommandImpl message = (JoinRequestCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("clusterTag", message.clusterTag());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("node", message.node());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("version", message.version());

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
