package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class FinishTxCommandV1SerializationFactory implements MessageSerializationFactory<FinishTxCommandV1> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public FinishTxCommandV1SerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<FinishTxCommandV1> createDeserializer() {
        return new FinishTxCommandV1Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<FinishTxCommandV1> createSerializer() {
        return FinishTxCommandV1Serializer.INSTANCE;
    }
}
