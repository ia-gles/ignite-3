package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotMvDataResponseSerializationFactory implements MessageSerializationFactory<SnapshotMvDataResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotMvDataResponseSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotMvDataResponse> createDeserializer() {
        return new SnapshotMvDataResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotMvDataResponse> createSerializer() {
        return SnapshotMvDataResponseSerializer.INSTANCE;
    }
}
