package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class QueryStartRequestSerializationFactory implements MessageSerializationFactory<QueryStartRequest> {
    private final SqlQueryMessagesFactory messageFactory;

    public QueryStartRequestSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<QueryStartRequest> createDeserializer() {
        return new QueryStartRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<QueryStartRequest> createSerializer() {
        return QueryStartRequestSerializer.INSTANCE;
    }
}
