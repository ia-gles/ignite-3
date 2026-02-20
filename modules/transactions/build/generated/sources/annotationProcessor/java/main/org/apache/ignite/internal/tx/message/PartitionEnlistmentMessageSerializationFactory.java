package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class PartitionEnlistmentMessageSerializationFactory implements MessageSerializationFactory<PartitionEnlistmentMessage> {
    private final TxMessagesFactory messageFactory;

    public PartitionEnlistmentMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PartitionEnlistmentMessage> createDeserializer() {
        return new PartitionEnlistmentMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PartitionEnlistmentMessage> createSerializer() {
        return PartitionEnlistmentMessageSerializer.INSTANCE;
    }
}
