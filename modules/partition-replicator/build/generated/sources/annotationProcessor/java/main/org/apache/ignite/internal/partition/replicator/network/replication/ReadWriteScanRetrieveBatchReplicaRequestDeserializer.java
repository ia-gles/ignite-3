package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.util.BitSet;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadWriteScanRetrieveBatchReplicaRequestDeserializer implements MessageDeserializer<ReadWriteScanRetrieveBatchReplicaRequest> {
    private final ReadWriteScanRetrieveBatchReplicaRequestBuilder msg;

    ReadWriteScanRetrieveBatchReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readWriteScanRetrieveBatchReplicaRequest();
    }

    @Override
    public Class<ReadWriteScanRetrieveBatchReplicaRequest> klass() {
        return ReadWriteScanRetrieveBatchReplicaRequest.class;
    }

    @Override
    public ReadWriteScanRetrieveBatchReplicaRequest getMessage() {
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
                ReplicationGroupIdMessage tmp = reader.readMessage("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                UUID tmp = reader.readUuid("coordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.coordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                BinaryTupleMessage tmp = reader.readMessage("exactKey");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.exactKey(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                int tmp = reader.readInt("flags");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.flags(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                boolean tmp = reader.readBoolean("full");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.full(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                Integer tmp = reader.readBoxedInt("indexToUse");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.indexToUse(tmp);
                reader.incrementState();
            }
            // Falls through
            case 10: {
                BinaryTupleMessage tmp = reader.readMessage("lowerBoundPrefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.lowerBoundPrefix(tmp);
                reader.incrementState();
            }
            // Falls through
            case 11: {
                long tmp = reader.readLong("scanId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.scanId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 12: {
                boolean tmp = reader.readBoolean("skipDelayedAck");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.skipDelayedAck(tmp);
                reader.incrementState();
            }
            // Falls through
            case 13: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 14: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 15: {
                UUID tmp = reader.readUuid("transactionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.transactionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 16: {
                BinaryTupleMessage tmp = reader.readMessage("upperBoundPrefix");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.upperBoundPrefix(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ReadWriteScanRetrieveBatchReplicaRequest.class);
    }
}
