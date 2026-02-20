package org.apache.ignite.internal.partition.replicator.network.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.partition.replicator.network.PartitionReplicationMessagesFactory;

public class UpdateMinimumActiveTxBeginTimeCommandSerializationFactory implements MessageSerializationFactory<UpdateMinimumActiveTxBeginTimeCommand> {
    private final PartitionReplicationMessagesFactory messageFactory;

    public UpdateMinimumActiveTxBeginTimeCommandSerializationFactory(
            PartitionReplicationMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<UpdateMinimumActiveTxBeginTimeCommand> createDeserializer() {
        return new UpdateMinimumActiveTxBeginTimeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<UpdateMinimumActiveTxBeginTimeCommand> createSerializer() {
        return UpdateMinimumActiveTxBeginTimeCommandSerializer.INSTANCE;
    }
}
