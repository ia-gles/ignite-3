package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotTxDataRequestSerializationFactory implements MessageSerializationFactory<SnapshotTxDataRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotTxDataRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotTxDataRequest> createDeserializer() {
        return new SnapshotTxDataRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotTxDataRequest> createSerializer() {
        return SnapshotTxDataRequestSerializer.INSTANCE;
    }
}
