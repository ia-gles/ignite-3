package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class TimedBinaryRowMessageSerializationFactory implements MessageSerializationFactory<TimedBinaryRowMessage> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public TimedBinaryRowMessageSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TimedBinaryRowMessage> createDeserializer() {
        return new TimedBinaryRowMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TimedBinaryRowMessage> createSerializer() {
        return TimedBinaryRowMessageSerializer.INSTANCE;
    }
}
