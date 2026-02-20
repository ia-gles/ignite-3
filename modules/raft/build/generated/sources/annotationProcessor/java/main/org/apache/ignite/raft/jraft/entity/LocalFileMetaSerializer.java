package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalFileMetaSerializer implements MessageSerializer<LocalFileMetaOutter.LocalFileMeta> {
    public static final LocalFileMetaSerializer INSTANCE;

    static {
        INSTANCE = new LocalFileMetaSerializer();
    }

    private LocalFileMetaSerializer() {
    }

    @Override
    public boolean writeMessage(LocalFileMetaOutter.LocalFileMeta msg, MessageWriter writer) throws
            MessageMappingException {
        LocalFileMetaImpl message = (LocalFileMetaImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("checksum", message.checksum());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("sourceNumber", message.sourceNumber());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeByteArray("userMeta", message.userMeta());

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
