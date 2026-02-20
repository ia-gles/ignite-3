package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class HasDataRequestSerializationFactory implements MessageSerializationFactory<HasDataRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public HasDataRequestSerializationFactory(PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<HasDataRequest> createDeserializer() {
        return new HasDataRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<HasDataRequest> createSerializer() {
        return HasDataRequestSerializer.INSTANCE;
    }
}
