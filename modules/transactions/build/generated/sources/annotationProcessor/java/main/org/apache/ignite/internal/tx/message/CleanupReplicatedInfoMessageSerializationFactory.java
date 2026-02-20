package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CleanupReplicatedInfoMessageSerializationFactory implements MessageSerializationFactory<CleanupReplicatedInfoMessage> {
    private final TxMessagesFactory messageFactory;

    public CleanupReplicatedInfoMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CleanupReplicatedInfoMessage> createDeserializer() {
        return new CleanupReplicatedInfoMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CleanupReplicatedInfoMessage> createSerializer() {
        return CleanupReplicatedInfoMessageSerializer.INSTANCE;
    }
}
