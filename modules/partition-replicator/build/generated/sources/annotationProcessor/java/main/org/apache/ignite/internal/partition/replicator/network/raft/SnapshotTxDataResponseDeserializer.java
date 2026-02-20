package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import java.util.UUID;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;
import org.apache.ignite.internal.tx.message.TxMetaMessage;

class SnapshotTxDataResponseDeserializer implements MessageDeserializer<SnapshotTxDataResponse> {
    private final SnapshotTxDataResponseBuilder msg;

    SnapshotTxDataResponseDeserializer(PartitionReplicationMessagesFactory messageFactory) {
        this.msg = messageFactory.snapshotTxDataResponse();
    }

    @Override
    public Class<SnapshotTxDataResponse> klass() {
        return SnapshotTxDataResponse.class;
    }

    @Override
    public SnapshotTxDataResponse getMessage() {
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
                List<UUID> tmp = reader.readList("txIds", MessageCollectionItemType.UUID);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txIds(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<TxMetaMessage> tmp = reader.readList("txMeta", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.txMeta(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(SnapshotTxDataResponse.class);
    }
}
