package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class JoinReadyCommandSerializationFactory implements MessageSerializationFactory<JoinReadyCommand> {
    private final CmgMessagesFactory messageFactory;

    public JoinReadyCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<JoinReadyCommand> createDeserializer() {
        return new JoinReadyCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<JoinReadyCommand> createSerializer() {
        return JoinReadyCommandSerializer.INSTANCE;
    }
}
