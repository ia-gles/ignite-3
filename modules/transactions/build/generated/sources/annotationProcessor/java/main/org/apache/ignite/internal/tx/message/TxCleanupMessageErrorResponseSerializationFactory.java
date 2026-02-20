package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxCleanupMessageErrorResponseSerializationFactory implements MessageSerializationFactory<TxCleanupMessageErrorResponse> {
    private final TxMessagesFactory messageFactory;

    public TxCleanupMessageErrorResponseSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxCleanupMessageErrorResponse> createDeserializer() {
        return new TxCleanupMessageErrorResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxCleanupMessageErrorResponse> createSerializer() {
        return TxCleanupMessageErrorResponseSerializer.INSTANCE;
    }
}
