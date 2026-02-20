package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class FinishTxCommandV2SerializationFactory implements MessageSerializationFactory<FinishTxCommandV2> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public FinishTxCommandV2SerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<FinishTxCommandV2> createDeserializer() {
        return new FinishTxCommandV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<FinishTxCommandV2> createSerializer() {
        return FinishTxCommandV2Serializer.INSTANCE;
    }
}
