package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadWriteScanRetrieveBatchReplicaRequestSerializer implements MessageSerializer<ReadWriteScanRetrieveBatchReplicaRequest> {
    public static final ReadWriteScanRetrieveBatchReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReadWriteScanRetrieveBatchReplicaRequestSerializer();
    }

    private ReadWriteScanRetrieveBatchReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ReadWriteScanRetrieveBatchReplicaRequest msg, MessageWriter writer)
            throws MessageMappingException {
        ReadWriteScanRetrieveBatchReplicaRequestImpl message = (ReadWriteScanRetrieveBatchReplicaRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 17)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("batchSize", message.batchSize());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBitSet("columnsToInclude", message.columnsToInclude());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeMessage("commitPartitionId", message.commitPartitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeUuid("coordinatorId", message.coordinatorId());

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
                boolean written = writer.writeMessage("exactKey", message.exactKey());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 6: {
                boolean written = writer.writeInt("flags", message.flags());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 7: {
                boolean written = writer.writeBoolean("full", message.full());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 8: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 9: {
                boolean written = writer.writeBoxedInt("indexToUse", message.indexToUse());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 10: {
                boolean written = writer.writeMessage("lowerBoundPrefix", message.lowerBoundPrefix());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 11: {
                boolean written = writer.writeLong("scanId", message.scanId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 12: {
                boolean written = writer.writeBoolean("skipDelayedAck", message.skipDelayedAck());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 13: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 14: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 15: {
                boolean written = writer.writeUuid("transactionId", message.transactionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 16: {
                boolean written = writer.writeMessage("upperBoundPrefix", message.upperBoundPrefix());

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
