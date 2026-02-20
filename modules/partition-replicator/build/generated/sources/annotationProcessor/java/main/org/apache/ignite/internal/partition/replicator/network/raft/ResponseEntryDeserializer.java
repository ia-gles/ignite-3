package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Integer;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.partition.replicator.network.replication.BinaryRowMessage;

class ResponseEntryDeserializer implements MessageDeserializer<SnapshotMvDataResponse.ResponseEntry> {
    private final ResponseEntryBuilder msg;

    ResponseEntryDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.responseEntry();
    }

    @Override
    public Class<SnapshotMvDataResponse.ResponseEntry> klass() {
        return SnapshotMvDataResponse.ResponseEntry.class;
    }

    @Override
    public SnapshotMvDataResponse.ResponseEntry getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                int tmp = reader.readInt("commitPartitionId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitPartitionId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                Integer tmp = reader.readBoxedInt("commitTableOrZoneId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.commitTableOrZoneId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                UUID tmp = reader.readUuid("rowId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rowId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 3: {
                List<BinaryRowMessage> tmp = reader.readList("rowVersions", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rowVersions(tmp);
                reader.incrementState();
            }
            // Falls through
            case 4: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
            case 5: {
                long[] tmp = reader.readLongArray("timestamps");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamps(tmp);
                reader.incrementState();
            }
            // Falls through
            case 6: {
                UUID tmp = reader.readUuid("txId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotMvDataResponse.ResponseEntry.class);
    }
}
