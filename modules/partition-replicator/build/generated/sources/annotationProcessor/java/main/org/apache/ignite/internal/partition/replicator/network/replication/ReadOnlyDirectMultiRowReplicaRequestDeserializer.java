package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.nio.ByteBuffer;
import java.util.List;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class ReadOnlyDirectMultiRowReplicaRequestDeserializer implements MessageDeserializer<ReadOnlyDirectMultiRowReplicaRequest> {
    private final ReadOnlyDirectMultiRowReplicaRequestBuilder msg;

    ReadOnlyDirectMultiRowReplicaRequestDeserializer(
            PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.readOnlyDirectMultiRowReplicaRequest();
    }

    @Override
    public Class<ReadOnlyDirectMultiRowReplicaRequest> klass() {
        return ReadOnlyDirectMultiRowReplicaRequest.class;
    }

    @Override
    public ReadOnlyDirectMultiRowReplicaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                Long tmp = reader.readBoxedLong("enlistmentConsistencyToken");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.enlistmentConsistencyToken(tmp);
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
                int shiftedId = reader.readInt("requestType");

                if (!reader.isLastRead()) {
                    return false;
                }

                RequestType tmp = shiftedId == 0 ? null : RequestType.fromId(shiftedId - 1);

                msg.requestType(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                int tmp = reader.readInt("schemaVersion");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.schemaVersion(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                HybridTimestamp tmp = reader.readHybridTimestamp("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(ReadOnlyDirectMultiRowReplicaRequest.class);
    }
}
