package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class BuildIndexCommandV2SerializationFactory implements MessageSerializationFactory<BuildIndexCommandV2> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public BuildIndexCommandV2SerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BuildIndexCommandV2> createDeserializer() {
        return new BuildIndexCommandV2Deserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BuildIndexCommandV2> createSerializer() {
        return BuildIndexCommandV2Serializer.INSTANCE;
    }
}
