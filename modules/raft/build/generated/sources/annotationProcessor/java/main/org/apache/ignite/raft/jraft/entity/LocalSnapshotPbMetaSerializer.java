package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalSnapshotPbMetaSerializer implements MessageSerializer<LocalStorageOutter.LocalSnapshotPbMeta> {
    public static final LocalSnapshotPbMetaSerializer INSTANCE;

    static {
        INSTANCE = new LocalSnapshotPbMetaSerializer();
    }

    private LocalSnapshotPbMetaSerializer() {
    }

    @Override
    public boolean writeMessage(LocalStorageOutter.LocalSnapshotPbMeta msg, MessageWriter writer)
            throws MessageMappingException {
        LocalSnapshotPbMetaImpl message = (LocalSnapshotPbMetaImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("filesList", message.filesList(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("meta", message.meta());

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
