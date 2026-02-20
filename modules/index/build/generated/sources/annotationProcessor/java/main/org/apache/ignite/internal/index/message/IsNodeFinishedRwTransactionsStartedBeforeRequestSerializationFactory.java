package org.apache.ignite.internal.index.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class IsNodeFinishedRwTransactionsStartedBeforeRequestSerializationFactory implements MessageSerializationFactory<IsNodeFinishedRwTransactionsStartedBeforeRequest> {
    private final IndexMessagesFactory messageFactory;

    public IsNodeFinishedRwTransactionsStartedBeforeRequestSerializationFactory(
            IndexMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<IsNodeFinishedRwTransactionsStartedBeforeRequest> createDeserializer(
            ) {
        return new IsNodeFinishedRwTransactionsStartedBeforeRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<IsNodeFinishedRwTransactionsStartedBeforeRequest> createSerializer() {
        return IsNodeFinishedRwTransactionsStartedBeforeRequestSerializer.INSTANCE;
    }
}
