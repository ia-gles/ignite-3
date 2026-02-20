package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateCommandSerializationFactory implements MessageSerializationFactory<UpdateCommand> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateCommandSerializationFactory(PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateCommand> createDeserializer() {
        return new UpdateCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateCommand> createSerializer() {
        return UpdateCommandSerializer.INSTANCE;
    }
}
