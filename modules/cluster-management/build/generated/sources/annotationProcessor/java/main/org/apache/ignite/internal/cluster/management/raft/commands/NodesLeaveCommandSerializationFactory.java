package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class NodesLeaveCommandSerializationFactory implements MessageSerializationFactory<NodesLeaveCommand> {
    private final CmgMessagesFactory messageFactory;

    public NodesLeaveCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<NodesLeaveCommand> createDeserializer() {
        return new NodesLeaveCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<NodesLeaveCommand> createSerializer() {
        return NodesLeaveCommandSerializer.INSTANCE;
    }
}
