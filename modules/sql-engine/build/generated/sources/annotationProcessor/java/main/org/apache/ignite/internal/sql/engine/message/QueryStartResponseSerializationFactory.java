package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class QueryStartResponseSerializationFactory implements MessageSerializationFactory<QueryStartResponse> {
    private final SqlQueryMessagesFactory messageFactory;

    public QueryStartResponseSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<QueryStartResponse> createDeserializer() {
        return new QueryStartResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<QueryStartResponse> createSerializer() {
        return QueryStartResponseSerializer.INSTANCE;
    }
}
