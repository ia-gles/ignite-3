package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class QueryBatchRequestMessageSerializationFactory implements MessageSerializationFactory<QueryBatchRequestMessage> {
    private final SqlQueryMessagesFactory messageFactory;

    public QueryBatchRequestMessageSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<QueryBatchRequestMessage> createDeserializer() {
        return new QueryBatchRequestMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<QueryBatchRequestMessage> createSerializer() {
        return QueryBatchRequestMessageSerializer.INSTANCE;
    }
}
