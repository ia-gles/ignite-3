package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalPartitionStatesRequestSerializationFactory implements MessageSerializationFactory<LocalPartitionStatesRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalPartitionStatesRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalPartitionStatesRequest> createDeserializer() {
        return new LocalPartitionStatesRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalPartitionStatesRequest> createSerializer() {
        return LocalPartitionStatesRequestSerializer.INSTANCE;
    }
}
