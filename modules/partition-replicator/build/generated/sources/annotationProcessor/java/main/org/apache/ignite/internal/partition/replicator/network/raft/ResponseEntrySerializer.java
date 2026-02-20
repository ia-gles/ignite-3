package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ResponseEntrySerializer implements MessageSerializer<SnapshotMvDataResponse.ResponseEntry> {
    public static final ResponseEntrySerializer INSTANCE;

    static {
        INSTANCE = new ResponseEntrySerializer();
    }

    private ResponseEntrySerializer() {
    }

    @Override
    public boolean writeMessage(SnapshotMvDataResponse.ResponseEntry msg, MessageWriter writer)
            throws MessageMappingException {
        ResponseEntryImpl message = (ResponseEntryImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 7)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("commitPartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoxedInt("commitTableOrZoneId", message.commitTableOrZoneId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeUuid("rowId", message.rowId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeList("rowVersions", message.rowVersions(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeLongArray("timestamps", message.timestamps());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeUuid("txId", message.txId());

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
