package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteSwapRowReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteSwapRowReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteSwapRowReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteSwapRowReplicaRequest> createDeserializer() {
        return new ReadWriteSwapRowReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteSwapRowReplicaRequest> createSerializer() {
        return ReadWriteSwapRowReplicaRequestSerializer.INSTANCE;
    }
}
