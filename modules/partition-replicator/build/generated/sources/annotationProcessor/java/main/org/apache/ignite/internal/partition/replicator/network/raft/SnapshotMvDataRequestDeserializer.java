package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class SnapshotMvDataRequestDeserializer implements MessageDeserializer<SnapshotMvDataRequest> {
    private final SnapshotMvDataRequestBuilder msg;

    SnapshotMvDataRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotMvDataRequest();
    }

    @Override
    public Class<SnapshotMvDataRequest> klass() {
        return SnapshotMvDataRequest.class;
    }

    @Override
    public SnapshotMvDataRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("batchSizeHint");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.batchSizeHint(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                UUID tmp = reader.readUuid("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotMvDataRequest.class);
    }
}
