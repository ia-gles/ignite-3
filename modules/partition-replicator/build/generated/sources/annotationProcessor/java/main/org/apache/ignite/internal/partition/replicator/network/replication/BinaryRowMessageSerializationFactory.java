package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class BinaryRowMessageSerializationFactory implements MessageSerializationFactory<BinaryRowMessage> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public BinaryRowMessageSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BinaryRowMessage> createDeserializer() {
        return new BinaryRowMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BinaryRowMessage> createSerializer() {
        return BinaryRowMessageSerializer.INSTANCE;
    }
}
