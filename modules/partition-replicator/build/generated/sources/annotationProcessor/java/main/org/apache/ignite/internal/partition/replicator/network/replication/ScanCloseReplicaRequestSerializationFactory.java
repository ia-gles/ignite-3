package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class ScanCloseReplicaRequestSerializationFactory implements MessageSerializationFactory<ScanCloseReplicaRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public ScanCloseReplicaRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ScanCloseReplicaRequest> createDeserializer() {
        return new ScanCloseReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ScanCloseReplicaRequest> createSerializer() {
        return ScanCloseReplicaRequestSerializer.INSTANCE;
    }
}
