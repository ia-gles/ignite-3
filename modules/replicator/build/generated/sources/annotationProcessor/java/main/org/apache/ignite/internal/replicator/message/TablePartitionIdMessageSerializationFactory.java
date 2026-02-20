package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TablePartitionIdMessageSerializationFactory implements MessageSerializationFactory<TablePartitionIdMessage> {
    private final ReplicaMessagesFactory messageFactory;

    public TablePartitionIdMessageSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TablePartitionIdMessage> createDeserializer() {
        return new TablePartitionIdMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TablePartitionIdMessage> createSerializer() {
        return TablePartitionIdMessageSerializer.INSTANCE;
    }
}
