package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class RefuseJoinMessageSerializationFactory implements MessageSerializationFactory<RefuseJoinMessage> {
    private final CmgMessagesFactory messageFactory;

    public RefuseJoinMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RefuseJoinMessage> createDeserializer() {
        return new RefuseJoinMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RefuseJoinMessage> createSerializer() {
        return RefuseJoinMessageSerializer.INSTANCE;
    }
}
