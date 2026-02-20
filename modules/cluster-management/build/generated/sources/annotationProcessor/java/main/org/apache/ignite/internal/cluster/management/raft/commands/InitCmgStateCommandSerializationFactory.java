package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InitCmgStateCommandSerializationFactory implements MessageSerializationFactory<InitCmgStateCommand> {
    private final CmgMessagesFactory messageFactory;

    public InitCmgStateCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InitCmgStateCommand> createDeserializer() {
        return new InitCmgStateCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InitCmgStateCommand> createSerializer() {
        return InitCmgStateCommandSerializer.INSTANCE;
    }
}
