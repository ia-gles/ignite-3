package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CancelOperationResponseSerializationFactory implements MessageSerializationFactory<CancelOperationResponse> {
    private final SqlQueryMessagesFactory messageFactory;

    public CancelOperationResponseSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CancelOperationResponse> createDeserializer() {
        return new CancelOperationResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CancelOperationResponse> createSerializer() {
        return CancelOperationResponseSerializer.INSTANCE;
    }
}
