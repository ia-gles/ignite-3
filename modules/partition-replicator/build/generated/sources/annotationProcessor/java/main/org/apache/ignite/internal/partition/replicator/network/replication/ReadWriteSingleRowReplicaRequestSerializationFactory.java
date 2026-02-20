package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadWriteSingleRowReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadWriteSingleRowReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadWriteSingleRowReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadWriteSingleRowReplicaRequest> createDeserializer() {
        return new ReadWriteSingleRowReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadWriteSingleRowReplicaRequest> createSerializer() {
        return ReadWriteSingleRowReplicaRequestSerializer.INSTANCE;
    }
}
