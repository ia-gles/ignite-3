package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class SnapshotTxDataRequestDeserializer implements MessageDeserializer<SnapshotTxDataRequest> {
    private final SnapshotTxDataRequestBuilder msg;

    SnapshotTxDataRequestDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotTxDataRequest();
    }

    @Override
    public Class<SnapshotTxDataRequest> klass() {
        return SnapshotTxDataRequest.class;
    }

    @Override
    public SnapshotTxDataRequest getMessage() {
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
            case 1: {
                int tmp = reader.readInt("maxTransactionsInBatch");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.maxTransactionsInBatch(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotTxDataRequest.class);
    }
}
