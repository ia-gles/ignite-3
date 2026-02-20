package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadWriteMultiRowReplicaRequestSerializer implements MessageSerializer<ReadWriteMultiRowReplicaRequest> {
    public static final ReadWriteMultiRowReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReadWriteMultiRowReplicaRequestSerializer();
    }

    private ReadWriteMultiRowReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ReadWriteMultiRowReplicaRequest msg, MessageWriter writer) throws
            MessageMappingException {
        ReadWriteMultiRowReplicaRequestImpl message = (ReadWriteMultiRowReplicaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 13)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("binaryTuples", message.binaryTuples(), MessageCollectionItemType.BYTE_BUFFER);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("commitPartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeUuid("coordinatorId", message.coordinatorId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeBitSet("deleted", message.deleted());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeBoxedLong("enlistmentConsistencyToken", message.enlistmentConsistencyToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 5: {
                boolean written = writer.writeBoolean("full", message.full());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 7: {
                int idShifted = message.requestType() == null ? 0 : message.requestType().id() + 1;
                        boolean written = writer.writeInt("requestType", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 8: {
                boolean written = writer.writeInt("schemaVersion", message.schemaVersion());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 9: {
                boolean written = writer.writeBoolean("skipDelayedAck", message.skipDelayedAck());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 10: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 11: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 12: {
                boolean written = writer.writeUuid("transactionId", message.transactionId());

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
