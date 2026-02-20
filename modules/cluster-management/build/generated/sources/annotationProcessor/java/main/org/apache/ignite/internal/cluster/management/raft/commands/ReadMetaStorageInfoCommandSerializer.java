package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadMetaStorageInfoCommandSerializer implements MessageSerializer<ReadMetaStorageInfoCommand> {
    public static final ReadMetaStorageInfoCommandSerializer INSTANCE;

    static {
        INSTANCE = new ReadMetaStorageInfoCommandSerializer();
    }

    private ReadMetaStorageInfoCommandSerializer() {
    }

    @Override
    public boolean writeMessage(ReadMetaStorageInfoCommand msg, MessageWriter writer) throws
            MessageMappingException {
        ReadMetaStorageInfoCommandImpl message = (ReadMetaStorageInfoCommandImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
