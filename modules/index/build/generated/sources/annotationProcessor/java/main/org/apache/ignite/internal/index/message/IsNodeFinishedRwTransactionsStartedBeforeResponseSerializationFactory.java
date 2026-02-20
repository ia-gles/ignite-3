package org.apache.ignite.internal.index.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class IsNodeFinishedRwTransactionsStartedBeforeResponseSerializationFactory implements MessageSerializationFactory<IsNodeFinishedRwTransactionsStartedBeforeResponse> {
    private final IndexMessagesFactory messageFactory;

    public IsNodeFinishedRwTransactionsStartedBeforeResponseSerializationFactory(
            IndexMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<IsNodeFinishedRwTransactionsStartedBeforeResponse> createDeserializer(
            ) {
        return new IsNodeFinishedRwTransactionsStartedBeforeResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<IsNodeFinishedRwTransactionsStartedBeforeResponse> createSerializer() {
        return IsNodeFinishedRwTransactionsStartedBeforeResponseSerializer.INSTANCE;
    }
}
