package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalPartitionStatesResponseSerializationFactory implements MessageSerializationFactory<LocalPartitionStatesResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalPartitionStatesResponseSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalPartitionStatesResponse> createDeserializer() {
        return new LocalPartitionStatesResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalPartitionStatesResponse> createSerializer() {
        return LocalPartitionStatesResponseSerializer.INSTANCE;
    }
}
