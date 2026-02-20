package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadOnlyScanRetrieveBatchReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadOnlyScanRetrieveBatchReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadOnlyScanRetrieveBatchReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadOnlyScanRetrieveBatchReplicaRequest> createDeserializer() {
        return new ReadOnlyScanRetrieveBatchReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadOnlyScanRetrieveBatchReplicaRequest> createSerializer() {
        return ReadOnlyScanRetrieveBatchReplicaRequestSerializer.INSTANCE;
    }
}
