package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadLogicalTopologyCommandSerializer implements MessageSerializer<ReadLogicalTopologyCommand> {
    public static final ReadLogicalTopologyCommandSerializer INSTANCE;

    static {
        INSTANCE = new ReadLogicalTopologyCommandSerializer();
    }

    private ReadLogicalTopologyCommandSerializer() {
    }

    @Override
    public boolean writeMessage(ReadLogicalTopologyCommand msg, MessageWriter writer) throws
            MessageMappingException {
        ReadLogicalTopologyCommandImpl message = (ReadLogicalTopologyCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
