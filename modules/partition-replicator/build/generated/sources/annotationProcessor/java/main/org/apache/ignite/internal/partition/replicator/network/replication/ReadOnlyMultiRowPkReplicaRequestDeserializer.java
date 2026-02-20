package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadOnlyMultiRowPkReplicaRequestDeserializer implements MessageDeserializer<ReadOnlyMultiRowPkReplicaRequest> {
    private final ReadOnlyMultiRowPkReplicaRequestBuilder msg;

    ReadOnlyMultiRowPkReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readOnlyMultiRowPkReplicaRequest();
    }

    @Override
    public Class<ReadOnlyMultiRowPkReplicaRequest> klass() {
        return ReadOnlyMultiRowPkReplicaRequest.class;
    }

    @Override
    public ReadOnlyMultiRowPkReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                UUID tmp = reader.readUuid("coordinatorId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.coordinatorId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<ByteBuffer> tmp = reader.readList("primaryKeys", MessageCollectionItemType.BYTE_BUFFER);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.primaryKeys(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                HybridTimestamp tmp = reader.readHybridTimestamp("readTimestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.readTimestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                int shiftedId = reader.readInt("requestType");

                if (!reader.isLastRead()) {
                    return false;
                }

                RequestType tmp = shiftedId == 0 ? null : RequestType.fromId(shiftedId - 1);

                msg.requestType(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                int tmp = reader.readInt("schemaVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.schemaVersion(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 7: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
            case 8: {
                UUID tmp = reader.readUuid("transactionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.transactionId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ReadOnlyMultiRowPkReplicaRequest.class);
    }
}
