package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateCommandV2SerializationFactory implements MessageSerializationFactory<UpdateCommandV2> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateCommandV2SerializationFactory(PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateCommandV2> createDeserializer() {
        return new UpdateCommandV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateCommandV2> createSerializer() {
        return UpdateCommandV2Serializer.INSTANCE;
    }
}
