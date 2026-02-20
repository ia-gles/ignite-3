package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ResetClusterMessageSerializationFactory implements MessageSerializationFactory<ResetClusterMessage> {
    private final SystemDisasterRecoveryMessagesFactory messageFactory;

    public ResetClusterMessageSerializationFactory(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ResetClusterMessage> createDeserializer() {
        return new ResetClusterMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ResetClusterMessage> createSerializer() {
        return ResetClusterMessageSerializer.INSTANCE;
    }
}
