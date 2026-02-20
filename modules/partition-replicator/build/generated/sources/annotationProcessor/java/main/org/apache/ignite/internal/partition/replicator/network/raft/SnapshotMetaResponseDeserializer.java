package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class SnapshotMetaResponseDeserializer implements MessageDeserializer<SnapshotMetaResponse> {
    private final SnapshotMetaResponseBuilder msg;

    SnapshotMetaResponseDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotMetaResponse();
    }

    @Override
    public Class<SnapshotMetaResponse> klass() {
        return SnapshotMetaResponse.class;
    }

    @Override
    public SnapshotMetaResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                PartitionSnapshotMeta tmp = reader.readMessage("meta");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.meta(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotMetaResponse.class);
    }
}
