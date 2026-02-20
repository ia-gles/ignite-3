package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BuildIndexReplicaRequestSerializer implements MessageSerializer<BuildIndexReplicaRequest> {
    public static final BuildIndexReplicaRequestSerializer INSTANCE;

    static {
        INSTANCE = new BuildIndexReplicaRequestSerializer();
    }

    private BuildIndexReplicaRequestSerializer() {
    }

    @Override
    public boolean writeMessage(BuildIndexReplicaRequest msg, MessageWriter writer) throws
            MessageMappingException {
        BuildIndexReplicaRequestImpl message = (BuildIndexReplicaRequestImpl) msg;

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
                boolean written = writer.writeBoolean("finish", message.finish());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeInt("indexId", message.indexId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeList("rowIds", message.rowIds(), MessageCollectionItemType.UUID);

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
