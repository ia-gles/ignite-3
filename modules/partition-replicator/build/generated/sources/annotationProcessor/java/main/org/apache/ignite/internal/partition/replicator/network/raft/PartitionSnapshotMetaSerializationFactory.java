package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class PartitionSnapshotMetaSerializationFactory implements MessageSerializationFactory<PartitionSnapshotMeta> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public PartitionSnapshotMetaSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PartitionSnapshotMeta> createDeserializer() {
        return new PartitionSnapshotMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PartitionSnapshotMeta> createSerializer() {
        return PartitionSnapshotMetaSerializer.INSTANCE;
    }
}
