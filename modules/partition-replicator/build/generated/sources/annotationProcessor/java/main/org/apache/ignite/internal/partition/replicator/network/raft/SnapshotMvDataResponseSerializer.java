package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SnapshotMvDataResponseSerializer implements MessageSerializer<SnapshotMvDataResponse> {
    public static final SnapshotMvDataResponseSerializer INSTANCE;

    static {
        INSTANCE = new SnapshotMvDataResponseSerializer();
    }

    private SnapshotMvDataResponseSerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotMvDataResponse msg, MessageWriter writer) throws
            MessageMappingException {
        SnapshotMvDataResponseImpl message = (SnapshotMvDataResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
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
                boolean written = writer.writeList("rows", message.rows(), MessageCollectionItemType.MSG);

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
