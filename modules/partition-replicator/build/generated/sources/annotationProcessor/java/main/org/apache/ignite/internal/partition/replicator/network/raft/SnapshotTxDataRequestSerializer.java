package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotTxDataRequestSerializer implements MessageSerializer<SnapshotTxDataRequest> {
    public static final SnapshotTxDataRequestSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotTxDataRequestSerializer();
    }

    private SnapshotTxDataRequestSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotTxDataRequest msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotTxDataRequestImpl message = (SnapshotTxDataRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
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
            case 1: {
                boolean written = writer.writeInt("maxTransactionsInBatch", message.maxTransactionsInBatch());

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
