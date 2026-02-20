package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxStateCoordinatorRequestSerializationFactory implements MessageSerializationFactory<TxStateCoordinatorRequest> {
    private final TxMessagesFactory messageFactory;

    public TxStateCoordinatorRequestSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxStateCoordinatorRequest> createDeserializer() {
        return new TxStateCoordinatorRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxStateCoordinatorRequest> createSerializer() {
        return TxStateCoordinatorRequestSerializer.INSTANCE;
    }
}
