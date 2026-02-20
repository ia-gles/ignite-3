package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

class SnapshotMvDataResponseDeserializer implements MessageDeserializer<SnapshotMvDataResponse> {
    private final SnapshotMvDataResponseBuilder msg;

    SnapshotMvDataResponseDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotMvDataResponse();
    }

    @Override
    public Class<SnapshotMvDataResponse> klass() {
        return SnapshotMvDataResponse.class;
    }

    @Override
    public SnapshotMvDataResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                boolean tmp = reader.readBoolean("finish");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.finish(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                List<SnapshotMvDataResponse.ResponseEntry> tmp = reader.readList("rows", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.rows(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotMvDataResponse.class);
    }
}
