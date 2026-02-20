package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalTablePartitionStateRequestSerializationFactory implements MessageSerializationFactory<LocalTablePartitionStateRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalTablePartitionStateRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalTablePartitionStateRequest> createDeserializer() {
        return new LocalTablePartitionStateRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalTablePartitionStateRequest> createSerializer() {
        return LocalTablePartitionStateRequestSerializer.INSTANCE;
    }
}
