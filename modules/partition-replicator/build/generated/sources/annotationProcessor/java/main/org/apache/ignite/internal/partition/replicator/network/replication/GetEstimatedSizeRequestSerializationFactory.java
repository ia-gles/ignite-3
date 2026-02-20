package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class GetEstimatedSizeRequestSerializationFactory implements MessageSerializationFactory<GetEstimatedSizeRequest> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public GetEstimatedSizeRequestSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetEstimatedSizeRequest> createDeserializer() {
        return new GetEstimatedSizeRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetEstimatedSizeRequest> createSerializer() {
        return GetEstimatedSizeRequestSerializer.INSTANCE;
    }
}
