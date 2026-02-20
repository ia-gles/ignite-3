package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadOnlyDirectMultiRowReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadOnlyDirectMultiRowReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadOnlyDirectMultiRowReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadOnlyDirectMultiRowReplicaRequest> createDeserializer() {
        return new ReadOnlyDirectMultiRowReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadOnlyDirectMultiRowReplicaRequest> createSerializer() {
        return ReadOnlyDirectMultiRowReplicaRequestSerializer.INSTANCE;
    }
}
