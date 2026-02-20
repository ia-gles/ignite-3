package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateCommitPartitionRequestSerializationFactory implements MessageSerializationFactory<TxStateCommitPartitionRequest> {
    private final TxMessagesFactory messageFactory;

    public TxStateCommitPartitionRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateCommitPartitionRequest> createDeserializer() {
        return new TxStateCommitPartitionRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateCommitPartitionRequest> createSerializer() {
        return TxStateCommitPartitionRequestSerializer.INSTANCE;
    }
}
