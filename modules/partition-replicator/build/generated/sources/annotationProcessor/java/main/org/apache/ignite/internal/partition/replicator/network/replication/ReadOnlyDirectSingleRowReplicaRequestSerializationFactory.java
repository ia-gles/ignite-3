package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ReadOnlyDirectSingleRowReplicaRequestSerializationFactory implements MessageSerializationFactory<ReadOnlyDirectSingleRowReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ReadOnlyDirectSingleRowReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadOnlyDirectSingleRowReplicaRequest> createDeserializer() {
        return new ReadOnlyDirectSingleRowReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadOnlyDirectSingleRowReplicaRequest> createSerializer() {
        return ReadOnlyDirectSingleRowReplicaRequestSerializer.INSTANCE;
    }
}
