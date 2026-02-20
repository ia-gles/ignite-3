package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReadLogicalTopologyCommandSerializationFactory implements MessageSerializationFactory<ReadLogicalTopologyCommand> {
    private final CmgMessagesFactory messageFactory;

    public ReadLogicalTopologyCommandSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReadLogicalTopologyCommand> createDeserializer() {
        return new ReadLogicalTopologyCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReadLogicalTopologyCommand> createSerializer() {
        return ReadLogicalTopologyCommandSerializer.INSTANCE;
    }
}
