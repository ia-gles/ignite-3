package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteMultiRowReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteMultiRowReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteMultiRowReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteMultiRowReplicaRequest> createDeserializer() {
        return new ReadWriteMultiRowReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteMultiRowReplicaRequest> createSerializer() {
        return ReadWriteMultiRowReplicaRequestSerializer.INSTANCE;
    }
}
