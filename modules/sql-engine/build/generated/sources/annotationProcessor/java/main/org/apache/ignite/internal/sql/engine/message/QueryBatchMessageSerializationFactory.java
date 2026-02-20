package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class QueryBatchMessageSerializationFactory implements MessageSerializationFactory<QueryBatchMessage> {
    private final SqlQueryMessagesFactory messageFactory;

    public QueryBatchMessageSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<QueryBatchMessage> createDeserializer() {
        return new QueryBatchMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<QueryBatchMessage> createSerializer() {
        return QueryBatchMessageSerializer.INSTANCE;
    }
}
