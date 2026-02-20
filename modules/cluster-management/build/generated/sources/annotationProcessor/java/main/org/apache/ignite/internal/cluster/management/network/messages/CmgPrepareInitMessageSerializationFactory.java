package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CmgPrepareInitMessageSerializationFactory implements MessageSerializationFactory<CmgPrepareInitMessage> {
    private final CmgMessagesFactory messageFactory;

    public CmgPrepareInitMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CmgPrepareInitMessage> createDeserializer() {
        return new CmgPrepareInitMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CmgPrepareInitMessage> createSerializer() {
        return CmgPrepareInitMessageSerializer.INSTANCE;
    }
}
