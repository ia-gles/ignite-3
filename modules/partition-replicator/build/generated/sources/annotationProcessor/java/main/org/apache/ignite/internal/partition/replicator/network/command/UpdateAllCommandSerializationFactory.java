package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateAllCommandSerializationFactory implements MessageSerializationFactory<UpdateAllCommand> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateAllCommandSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateAllCommand> createDeserializer() {
        return new UpdateAllCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateAllCommand> createSerializer() {
        return UpdateAllCommandSerializer.INSTANCE;
    }
}
