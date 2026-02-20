package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadOnlySingleRowPkReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadOnlySingleRowPkReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadOnlySingleRowPkReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadOnlySingleRowPkReplicaRequest> createDeserializer() {
        return new ReadOnlySingleRowPkReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadOnlySingleRowPkReplicaRequest> createSerializer() {
        return ReadOnlySingleRowPkReplicaRequestSerializer.INSTANCE;
    }
}
