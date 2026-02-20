package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotMetaResponseSerializer implements MessageSerializer<SnapshotMetaResponse> {
    public static final SnapshotMetaResponseSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotMetaResponseSerializer();
    }

    private SnapshotMetaResponseSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotMetaResponse msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotMetaResponseImpl message = (SnapshotMetaResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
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
        }

        return true;
    }
}
