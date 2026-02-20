package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Class;
import java.lang.Long;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.hlc.HybridTimestamp;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.replicator.message.ReplicationGroupIdMessage;

class BuildIndexReplicaRequestDeserializer implements MessageDeserializer<BuildIndexReplicaRequest> {
    private final BuildIndexReplicaRequestBuilder msg;

    BuildIndexReplicaRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.buildIndexReplicaRequest();
    }

    @Override
    public Class<BuildIndexReplicaRequest> klass() {
        return BuildIndexReplicaRequest.class;
    }

    @Override
    public BuildIndexReplicaRequest getMessage() {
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
                boolean tmp = reader.readBoolean("finish");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.finish(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                ReplicationGroupIdMessage tmp = reader.readMessage("groupId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                int tmp = reader.readInt("indexId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.indexId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                List<UUID> tmp = reader.readList("rowIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rowIds(tmp);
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

        return reader.afterMessageRead(BuildIndexReplicaRequest.class);
    }
}
