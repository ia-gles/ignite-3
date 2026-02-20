package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadOnlyDirectMultiRowReplicaRequestSerializer implements MessageSerializer<ReadOnlyDirectMultiRowReplicaRequest> {
    public static final ReadOnlyDirectMultiRowReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReadOnlyDirectMultiRowReplicaRequestSerializer();
    }

    private ReadOnlyDirectMultiRowReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ReadOnlyDirectMultiRowReplicaRequest msg, MessageWriter writer)
            throws MessageMappingException {
        ReadOnlyDirectMultiRowReplicaRequestImpl message = (ReadOnlyDirectMultiRowReplicaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 7)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoxedLong("enlistmentConsistencyToken", message.enlistmentConsistencyToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeList("primaryKeys", message.primaryKeys(), MessageCollectionItemType.BYTE_BUFFER);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                int idShifted = message.requestType() == null ? 0 : message.requestType().id() + 1;
                        boolean written = writer.writeInt("requestType", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeInt("schemaVersion", message.schemaVersion());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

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
