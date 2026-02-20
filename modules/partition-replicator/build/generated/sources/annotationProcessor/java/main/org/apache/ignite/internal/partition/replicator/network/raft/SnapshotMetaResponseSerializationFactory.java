package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotMetaResponseSerializationFactory implements MessageSerializationFactory<SnapshotMetaResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotMetaResponseSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotMetaResponse> createDeserializer() {
        return new SnapshotMetaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotMetaResponse> createSerializer() {
        return SnapshotMetaResponseSerializer.INSTANCE;
    }
}
