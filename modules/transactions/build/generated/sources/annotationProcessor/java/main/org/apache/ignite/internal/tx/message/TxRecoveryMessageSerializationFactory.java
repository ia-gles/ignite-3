package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TxRecoveryMessageSerializationFactory implements MessageSerializationFactory<TxRecoveryMessage> {
    private final TxMessagesFactory messageFactory;

    public TxRecoveryMessageSerializationFactory(TxMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TxRecoveryMessage> createDeserializer() {
        return new TxRecoveryMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TxRecoveryMessage> createSerializer() {
        return TxRecoveryMessageSerializer.INSTANCE;
    }
}
