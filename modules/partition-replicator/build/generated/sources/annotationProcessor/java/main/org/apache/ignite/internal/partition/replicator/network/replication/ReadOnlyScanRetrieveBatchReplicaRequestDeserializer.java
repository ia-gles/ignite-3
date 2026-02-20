package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.util.BitSet;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadOnlyScanRetrieveBatchReplicaRequestDeserializer implements MessageDeserializer<ReadOnlyScanRetrieveBatchReplicaRequest> {
    private final ReadOnlyScanRetrieveBatchReplicaRequestBuilder msg;

    ReadOnlyScanRetrieveBatchReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readOnlyScanRetrieveBatchReplicaRequest();
    }

    @Override
    public Class<ReadOnlyScanRetrieveBatchReplicaRequest> klass() {
        return ReadOnlyScanRetrieveBatchReplicaRequest.class;
    }

    @Override
    public ReadOnlyScanRetrieveBatchReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("batchSize");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.batchSize(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                BitSet tmp = reader.readBitSet("columnsToInclude");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.columnsToInclude(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                UUID tmp = reader.readUuid("coordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.coordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                BinaryTupleMessage tmp = reader.readMessage("exactKey");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.exactKey(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                int tmp = reader.readInt("flags");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.flags(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                Integer tmp = reader.readBoxedInt("indexToUse");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.indexToUse(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                BinaryTupleMessage tmp = reader.readMessage("lowerBoundPrefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lowerBoundPrefix(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                HybridTimestamp tmp = reader.readHybridTimestamp("readTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                long tmp = reader.readLong("scanId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.scanId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 10: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 11: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 12: {
                UUID tmp = reader.readUuid("transactionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.transactionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 13: {
                BinaryTupleMessage tmp = reader.readMessage("upperBoundPrefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.upperBoundPrefix(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ReadOnlyScanRetrieveBatchReplicaRequest.class);
    }
}
