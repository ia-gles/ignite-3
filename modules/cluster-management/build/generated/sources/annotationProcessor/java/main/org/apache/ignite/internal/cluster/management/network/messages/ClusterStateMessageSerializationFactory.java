package org.apache.ignite.internal.cluster.management.network.messages;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClusterStateMessageSerializationFactory implements MessageSerializationFactory<ClusterStateMessage> {
    private final CmgMessagesFactory messageFactory;

    public ClusterStateMessageSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClusterStateMessage> createDeserializer() {
        return new ClusterStateMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClusterStateMessage> createSerializer() {
        return ClusterStateMessageSerializer.INSTANCE;
    }
}
