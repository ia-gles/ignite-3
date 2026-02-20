package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotTxDataResponseSerializer implements MessageSerializer<SnapshotTxDataResponse> {
    public static final SnapshotTxDataResponseSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotTxDataResponseSerializer();
    }

    private SnapshotTxDataResponseSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotTxDataResponse msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotTxDataResponseImpl message = (SnapshotTxDataResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("finish", message.finish());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeList("txIds", message.txIds(), MessageCollectionItemType.UUID);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeList("txMeta", message.txMeta(), MessageCollectionItemType.MSG);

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
