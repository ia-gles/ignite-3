package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotMetaRequestSerializer implements MessageSerializer<SnapshotMetaRequest> {
    public static final SnapshotMetaRequestSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotMetaRequestSerializer();
    }

    private SnapshotMetaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotMetaRequest msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotMetaRequestImpl message = (SnapshotMetaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeUuid("id", message.id());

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
