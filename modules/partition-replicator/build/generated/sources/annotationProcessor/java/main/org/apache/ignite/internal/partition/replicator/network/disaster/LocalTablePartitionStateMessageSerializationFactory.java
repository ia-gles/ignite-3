package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalTablePartitionStateMessageSerializationFactory implements MessageSerializationFactory<LocalTablePartitionStateMessage> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalTablePartitionStateMessageSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalTablePartitionStateMessage> createDeserializer() {
        return new LocalTablePartitionStateMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalTablePartitionStateMessage> createSerializer() {
        return LocalTablePartitionStateMessageSerializer.INSTANCE;
    }
}
