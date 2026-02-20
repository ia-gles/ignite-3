package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class SnapshotMetaRequestDeserializer implements MessageDeserializer<SnapshotMetaRequest> {
    private final SnapshotMetaRequestBuilder msg;

    SnapshotMetaRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotMetaRequest();
    }

    @Override
    public Class<SnapshotMetaRequest> klass() {
        return SnapshotMetaRequest.class;
    }

    @Override
    public SnapshotMetaRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                UUID tmp = reader.readUuid("id");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.id(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotMetaRequest.class);
    }
}
