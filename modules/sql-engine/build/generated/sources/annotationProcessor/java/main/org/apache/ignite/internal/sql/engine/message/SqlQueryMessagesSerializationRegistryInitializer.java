package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class SqlQueryMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new SqlQueryMessagesFactory();

        registry.registerFactory(QueryStartResponseImpl.GROUP_TYPE, QueryStartResponseImpl.TYPE, new QueryStartResponseSerializationFactory(messageFactory));
        registry.registerFactory(CancelOperationRequestImpl.GROUP_TYPE, CancelOperationRequestImpl.TYPE, new CancelOperationRequestSerializationFactory(messageFactory));
        registry.registerFactory(ErrorMessageImpl.GROUP_TYPE, ErrorMessageImpl.TYPE, new ErrorMessageSerializationFactory(messageFactory));
        registry.registerFactory(QueryCloseMessageImpl.GROUP_TYPE, QueryCloseMessageImpl.TYPE, new QueryCloseMessageSerializationFactory(messageFactory));
        registry.registerFactory(CancelOperationResponseImpl.GROUP_TYPE, CancelOperationResponseImpl.TYPE, new CancelOperationResponseSerializationFactory(messageFactory));
        registry.registerFactory(QueryStartRequestImpl.GROUP_TYPE, QueryStartRequestImpl.TYPE, new QueryStartRequestSerializationFactory(messageFactory));
        registry.registerFactory(QueryBatchRequestMessageImpl.GROUP_TYPE, QueryBatchRequestMessageImpl.TYPE, new QueryBatchRequestMessageSerializationFactory(messageFactory));
        registry.registerFactory(QueryBatchMessageImpl.GROUP_TYPE, QueryBatchMessageImpl.TYPE, new QueryBatchMessageSerializationFactory(messageFactory));
    }
}
