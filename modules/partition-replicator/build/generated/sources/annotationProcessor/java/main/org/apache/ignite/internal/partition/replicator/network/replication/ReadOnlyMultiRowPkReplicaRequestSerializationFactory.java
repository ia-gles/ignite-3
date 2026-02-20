package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadOnlyMultiRowPkReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadOnlyMultiRowPkReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadOnlyMultiRowPkReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadOnlyMultiRowPkReplicaRequest> createDeserializer() {
        return new ReadOnlyMultiRowPkReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadOnlyMultiRowPkReplicaRequest> createSerializer() {
        return ReadOnlyMultiRowPkReplicaRequestSerializer.INSTANCE;
    }
}
