package org.apache.ignite.internal.index.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class IndexMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new IndexMessagesFactory();

        registry.registerFactory(IsNodeFinishedRwTransactionsStartedBeforeResponseImpl.GROUP_TYPE, IsNodeFinishedRwTransactionsStartedBeforeResponseImpl.TYPE, new IsNodeFinishedRwTransactionsStartedBeforeResponseSerializationFactory(messageFactory));
        registry.registerFactory(IsNodeFinishedRwTransactionsStartedBeforeRequestImpl.GROUP_TYPE, IsNodeFinishedRwTransactionsStartedBeforeRequestImpl.TYPE, new IsNodeFinishedRwTransactionsStartedBeforeRequestSerializationFactory(messageFactory));
    }
}
