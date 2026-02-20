package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotMetaRequestSerializationFactory implements MessageSerializationFactory<SnapshotMetaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotMetaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotMetaRequest> createDeserializer() {
        return new SnapshotMetaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotMetaRequest> createSerializer() {
        return SnapshotMetaRequestSerializer.INSTANCE;
    }
}
