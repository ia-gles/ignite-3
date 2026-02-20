package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadValidatedNodesCommandSerializer implements MessageSerializer<ReadValidatedNodesCommand> {
    public static final ReadValidatedNodesCommandSerializer INSTANCE;

    static {
        INSTANCE = new ReadValidatedNodesCommandSerializer();
    }

    private ReadValidatedNodesCommandSerializer() {
    }

    @Override
    public boolean writeMessage(ReadValidatedNodesCommand msg, MessageWriter writer) throws
            MessageMappingException {
        ReadValidatedNodesCommandImpl message = (ReadValidatedNodesCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
