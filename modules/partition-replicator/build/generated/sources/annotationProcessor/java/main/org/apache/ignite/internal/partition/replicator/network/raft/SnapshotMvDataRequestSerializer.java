package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotMvDataRequestSerializer implements MessageSerializer<SnapshotMvDataRequest> {
    public static final SnapshotMvDataRequestSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotMvDataRequestSerializer();
    }

    private SnapshotMvDataRequestSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotMvDataRequest msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotMvDataRequestImpl message = (SnapshotMvDataRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("batchSizeHint", message.batchSizeHint());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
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
