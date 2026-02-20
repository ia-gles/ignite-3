package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class LocalPartitionStateMessageSerializationFactory implements MessageSerializationFactory<LocalPartitionStateMessage> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public LocalPartitionStateMessageSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalPartitionStateMessage> createDeserializer() {
        return new LocalPartitionStateMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalPartitionStateMessage> createSerializer() {
        return LocalPartitionStateMessageSerializer.INSTANCE;
    }
}
