package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class BinaryTupleMessageSerializationFactory implements MessageSerializationFactory<BinaryTupleMessage> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public BinaryTupleMessageSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BinaryTupleMessage> createDeserializer() {
        return new BinaryTupleMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BinaryTupleMessage> createSerializer() {
        return BinaryTupleMessageSerializer.INSTANCE;
    }
}
