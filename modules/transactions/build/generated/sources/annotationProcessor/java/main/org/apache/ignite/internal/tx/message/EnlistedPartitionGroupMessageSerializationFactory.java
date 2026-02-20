package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class EnlistedPartitionGroupMessageSerializationFactory implements MessageSerializationFactory<EnlistedPartitionGroupMessage> {
    private final TxMessagesFactory messageFactory;

    public EnlistedPartitionGroupMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<EnlistedPartitionGroupMessage> createDeserializer() {
        return new EnlistedPartitionGroupMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<EnlistedPartitionGroupMessage> createSerializer() {
        return EnlistedPartitionGroupMessageSerializer.INSTANCE;
    }
}
