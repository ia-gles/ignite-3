package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class FileSerializer implements MessageSerializer<LocalStorageOutter.LocalSnapshotPbMeta.File> {
    public static final FileSerializer INSTANCE;

    static {
        INSTANCE = new FileSerializer();
    }

    private FileSerializer() {
    }

    @Override
    public boolean writeMessage(LocalStorageOutter.LocalSnapshotPbMeta.File msg,
            MessageWriter writer) throws MessageMappingException {
        FileImpl message = (FileImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("meta", message.meta());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("name", message.name());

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
