package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalTablePartitionStateResponseSerializationFactory implements MessageSerializationFactory<LocalTablePartitionStateResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalTablePartitionStateResponseSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalTablePartitionStateResponse> createDeserializer() {
        return new LocalTablePartitionStateResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalTablePartitionStateResponse> createSerializer() {
        return LocalTablePartitionStateResponseSerializer.INSTANCE;
    }
}
