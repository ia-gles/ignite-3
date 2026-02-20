package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class NodesLeaveCommandSerializer implements MessageSerializer<NodesLeaveCommand> {
    public static final NodesLeaveCommandSerializer INSTANCE;

    static {
        INSTANCE = new NodesLeaveCommandSerializer();
    }

    private NodesLeaveCommandSerializer() {
    }

    @Override
    public boolean writeMessage(NodesLeaveCommand msg, MessageWriter writer) throws
            MessageMappingException {
        NodesLeaveCommandImpl message = (NodesLeaveCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("nodes", message.nodes(), MessageCollectionItemType.MSG);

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
