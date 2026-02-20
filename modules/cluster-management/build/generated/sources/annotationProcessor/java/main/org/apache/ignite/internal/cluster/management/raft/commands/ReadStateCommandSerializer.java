package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadStateCommandSerializer implements MessageSerializer<ReadStateCommand> {
    public static final ReadStateCommandSerializer INSTANCE;

    static {
        INSTANCE = new ReadStateCommandSerializer();
    }

    private ReadStateCommandSerializer() {
    }

    @Override
    public boolean writeMessage(ReadStateCommand msg, MessageWriter writer) throws
            MessageMappingException {
        ReadStateCommandImpl message = (ReadStateCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
