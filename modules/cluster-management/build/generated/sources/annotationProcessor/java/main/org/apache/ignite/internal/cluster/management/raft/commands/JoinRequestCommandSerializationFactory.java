package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JoinRequestCommandSerializationFactory implements MessageSerializationFactory<JoinRequestCommand> {
    private final CmgMessagesFactory messageFactory;

    public JoinRequestCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JoinRequestCommand> createDeserializer() {
        return new JoinRequestCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JoinRequestCommand> createSerializer() {
        return JoinRequestCommandSerializer.INSTANCE;
    }
}
