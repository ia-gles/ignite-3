package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadWriteSwapRowReplicaRequestDeserializer implements MessageDeserializer<ReadWriteSwapRowReplicaRequest> {
    private final ReadWriteSwapRowReplicaRequestBuilder msg;

    ReadWriteSwapRowReplicaRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readWriteSwapRowReplicaRequest();
    }

    @Override
    public Class<ReadWriteSwapRowReplicaRequest> klass() {
        return ReadWriteSwapRowReplicaRequest.class;
    }

    @Override
    public ReadWriteSwapRowReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                ReplicationGroupIdMessage tmp = reader.readMessage("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("coordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.coordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                boolean tmp = reader.readBoolean("full");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.full(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                ByteBuffer tmp = reader.readByteBuffer("newBinaryTuple");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.newBinaryTuple(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                ByteBuffer tmp = reader.readByteBuffer("oldBinaryTuple");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.oldBinaryTuple(tmp);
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

        return reader.afterMessageRead(ReadWriteSwapRowReplicaRequest.class);
    }
}
