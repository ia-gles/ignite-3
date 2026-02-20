package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class PrepareInitCompleteMessageSerializationFactory implements MessageSerializationFactory<PrepareInitCompleteMessage> {
    private final CmgMessagesFactory messageFactory;

    public PrepareInitCompleteMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PrepareInitCompleteMessage> createDeserializer() {
        return new PrepareInitCompleteMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PrepareInitCompleteMessage> createSerializer() {
        return PrepareInitCompleteMessageSerializer.INSTANCE;
    }
}
