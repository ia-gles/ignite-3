package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReadValidatedNodesCommandSerializationFactory implements MessageSerializationFactory<ReadValidatedNodesCommand> {
    private final CmgMessagesFactory messageFactory;

    public ReadValidatedNodesCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadValidatedNodesCommand> createDeserializer() {
        return new ReadValidatedNodesCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadValidatedNodesCommand> createSerializer() {
        return ReadValidatedNodesCommandSerializer.INSTANCE;
    }
}
