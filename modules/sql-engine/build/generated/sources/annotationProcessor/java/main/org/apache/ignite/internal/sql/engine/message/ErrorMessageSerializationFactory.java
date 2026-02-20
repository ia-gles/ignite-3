package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ErrorMessageSerializationFactory implements MessageSerializationFactory<ErrorMessage> {
    private final SqlQueryMessagesFactory messageFactory;

    public ErrorMessageSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ErrorMessage> createDeserializer() {
        return new ErrorMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ErrorMessage> createSerializer() {
        return ErrorMessageSerializer.INSTANCE;
    }
}
