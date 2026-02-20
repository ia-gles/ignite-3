package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class BecomeMetastorageLeaderMessageSerializationFactory implements MessageSerializationFactory<BecomeMetastorageLeaderMessage> {
    private final SystemDisasterRecoveryMessagesFactory messageFactory;

    public BecomeMetastorageLeaderMessageSerializationFactory(
            SystemDisasterRecoveryMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<BecomeMetastorageLeaderMessage> createDeserializer() {
        return new BecomeMetastorageLeaderMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<BecomeMetastorageLeaderMessage> createSerializer() {
        return BecomeMetastorageLeaderMessageSerializer.INSTANCE;
    }
}
