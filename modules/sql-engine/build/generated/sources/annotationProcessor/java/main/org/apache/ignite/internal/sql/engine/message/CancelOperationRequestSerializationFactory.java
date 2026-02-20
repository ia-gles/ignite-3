package org.apache.ignite.internal.sql.engine.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CancelOperationRequestSerializationFactory implements MessageSerializationFactory<CancelOperationRequest> {
    private final SqlQueryMessagesFactory messageFactory;

    public CancelOperationRequestSerializationFactory(SqlQueryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CancelOperationRequest> createDeserializer() {
        return new CancelOperationRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CancelOperationRequest> createSerializer() {
        return CancelOperationRequestSerializer.INSTANCE;
    }
}
