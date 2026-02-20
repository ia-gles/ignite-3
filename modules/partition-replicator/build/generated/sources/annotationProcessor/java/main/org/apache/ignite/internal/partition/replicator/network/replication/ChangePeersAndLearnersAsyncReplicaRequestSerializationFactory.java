package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ChangePeersAndLearnersAsyncReplicaRequestSerializationFactory implements MessageSerializationFactory<ChangePeersAndLearnersAsyncReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ChangePeersAndLearnersAsyncReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ChangePeersAndLearnersAsyncReplicaRequest> createDeserializer() {
        return new ChangePeersAndLearnersAsyncReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ChangePeersAndLearnersAsyncReplicaRequest> createSerializer() {
        return ChangePeersAndLearnersAsyncReplicaRequestSerializer.INSTANCE;
    }
}
