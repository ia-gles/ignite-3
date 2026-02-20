package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class BuildIndexCommandSerializationFactory implements MessageSerializationFactory<BuildIndexCommand> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public BuildIndexCommandSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BuildIndexCommand> createDeserializer() {
        return new BuildIndexCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BuildIndexCommand> createSerializer() {
        return BuildIndexCommandSerializer.INSTANCE;
    }
}
