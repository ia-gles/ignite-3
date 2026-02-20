package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteScanRetrieveBatchReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteScanRetrieveBatchReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteScanRetrieveBatchReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteScanRetrieveBatchReplicaRequest> createDeserializer() {
        return new ReadWriteScanRetrieveBatchReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteScanRetrieveBatchReplicaRequest> createSerializer() {
        return ReadWriteScanRetrieveBatchReplicaRequestSerializer.INSTANCE;
    }
}
