package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class QueryCloseMessageSerializationFactory implements MessageSerializationFactory<QueryCloseMessage> {
    private final SqlQueryMessagesFactory messageFactory;

    public QueryCloseMessageSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<QueryCloseMessage> createDeserializer() {
        return new QueryCloseMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<QueryCloseMessage> createSerializer() {
        return QueryCloseMessageSerializer.INSTANCE;
    }
}
