package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class HasDataResponseSerializationFactory implements MessageSerializationFactory<HasDataResponse> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public HasDataResponseSerializationFactory(PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HasDataResponse> createDeserializer() {
        return new HasDataResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HasDataResponse> createSerializer() {
        return HasDataResponseSerializer.INSTANCE;
    }
}
