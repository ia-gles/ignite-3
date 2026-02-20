package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotTxDataResponseSerializationFactory implements MessageSerializationFactory<SnapshotTxDataResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotTxDataResponseSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotTxDataResponse> createDeserializer() {
        return new SnapshotTxDataResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotTxDataResponse> createSerializer() {
        return SnapshotTxDataResponseSerializer.INSTANCE;
    }
}
