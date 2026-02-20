package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteSingleRowPkReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteSingleRowPkReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteSingleRowPkReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteSingleRowPkReplicaRequest> createDeserializer() {
        return new ReadWriteSingleRowPkReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteSingleRowPkReplicaRequest> createSerializer() {
        return ReadWriteSingleRowPkReplicaRequestSerializer.INSTANCE;
    }
}
