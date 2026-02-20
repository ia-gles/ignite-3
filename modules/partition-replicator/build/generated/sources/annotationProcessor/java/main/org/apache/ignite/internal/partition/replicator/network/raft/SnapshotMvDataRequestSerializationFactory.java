package org.apache.ignite.internal.partition.replicator.network.raft;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class SnapshotMvDataRequestSerializationFactory implements MessageSerializationFactory<SnapshotMvDataRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public SnapshotMvDataRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SnapshotMvDataRequest> createDeserializer() {
        return new SnapshotMvDataRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SnapshotMvDataRequest> createSerializer() {
        return SnapshotMvDataRequestSerializer.INSTANCE;
    }
}
