package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteMultiRowPkReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteMultiRowPkReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteMultiRowPkReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteMultiRowPkReplicaRequest> createDeserializer() {
        return new ReadWriteMultiRowPkReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteMultiRowPkReplicaRequest> createSerializer() {
        return ReadWriteMultiRowPkReplicaRequestSerializer.INSTANCE;
    }
}
