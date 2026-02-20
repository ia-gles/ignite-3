package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class BuildIndexReplicaRequestSerializationFactory implements MessageSerializationFactory<BuildIndexReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public BuildIndexReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BuildIndexReplicaRequest> createDeserializer() {
        return new BuildIndexReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BuildIndexReplicaRequest> createSerializer() {
        return BuildIndexReplicaRequestSerializer.INSTANCE;
    }
}
