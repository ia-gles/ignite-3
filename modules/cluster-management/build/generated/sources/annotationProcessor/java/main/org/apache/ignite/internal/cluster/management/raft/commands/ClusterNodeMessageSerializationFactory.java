package org.apache.ignite.internal.cluster.management.raft.commands;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClusterNodeMessageSerializationFactory implements MessageSerializationFactory<ClusterNodeMessage> {
    private final CmgMessagesFactory messageFactory;

    public ClusterNodeMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClusterNodeMessage> createDeserializer() {
        return new ClusterNodeMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClusterNodeMessage> createSerializer() {
        return ClusterNodeMessageSerializer.INSTANCE;
    }
}
