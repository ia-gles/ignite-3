package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateMinimumActiveTxBeginTimeReplicaRequestSerializationFactory implements MessageSerializationFactory<UpdateMinimumActiveTxBeginTimeReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateMinimumActiveTxBeginTimeReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateMinimumActiveTxBeginTimeReplicaRequest> createDeserializer() {
        return new UpdateMinimumActiveTxBeginTimeReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateMinimumActiveTxBeginTimeReplicaRequest> createSerializer() {
        return UpdateMinimumActiveTxBeginTimeReplicaRequestSerializer.INSTANCE;
    }
}
