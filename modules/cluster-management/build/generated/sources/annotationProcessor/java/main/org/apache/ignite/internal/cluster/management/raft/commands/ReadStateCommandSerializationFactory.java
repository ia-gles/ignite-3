package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReadStateCommandSerializationFactory implements MessageSerializationFactory<ReadStateCommand> {
    private final CmgMessagesFactory messageFactory;

    public ReadStateCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadStateCommand> createDeserializer() {
        return new ReadStateCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadStateCommand> createSerializer() {
        return ReadStateCommandSerializer.INSTANCE;
    }
}
