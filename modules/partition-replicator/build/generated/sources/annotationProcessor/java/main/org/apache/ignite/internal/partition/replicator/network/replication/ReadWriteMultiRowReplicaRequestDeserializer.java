package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadWriteMultiRowReplicaRequestDeserializer implements MessageDeserializer<ReadWriteMultiRowReplicaRequest> {
    private final ReadWriteMultiRowReplicaRequestBuilder msg;

    ReadWriteMultiRowReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readWriteMultiRowReplicaRequest();
    }

    @Override
    public Class<ReadWriteMultiRowReplicaRequest> klass() {
        return ReadWriteMultiRowReplicaRequest.class;
    }

    @Override
    public ReadWriteMultiRowReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                List<ByteBuffer> tmp = reader.readList("binaryTuples", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.binaryTuples(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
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
                BitSet tmp = reader.readBitSet("deleted");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.deleted(tmp);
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
                boolean tmp = reader.readBoolean("full");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.full(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                int shiftedId = reader.readInt("requestType");

                if (!reader.isLastRead()) {
                    return false;
                }

                RequestType tmp = shiftedId == 0 ? null : RequestType.fromId(shiftedId - 1);

                msg.requestType(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                int tmp = reader.readInt("schemaVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.schemaVersion(tmp);
                reader.incrementState();
            }
            // Falls through
            case 9: {
                boolean tmp = reader.readBoolean("skipDelayedAck");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.skipDelayedAck(tmp);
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
        }

        return reader.afterMessageRead(ReadWriteMultiRowReplicaRequest.class);
    }
}
