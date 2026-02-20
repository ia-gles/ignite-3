package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateAllCommandV2SerializationFactory implements MessageSerializationFactory<UpdateAllCommandV2> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateAllCommandV2SerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateAllCommandV2> createDeserializer() {
        return new UpdateAllCommandV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateAllCommandV2> createSerializer() {
        return UpdateAllCommandV2Serializer.INSTANCE;
    }
}
