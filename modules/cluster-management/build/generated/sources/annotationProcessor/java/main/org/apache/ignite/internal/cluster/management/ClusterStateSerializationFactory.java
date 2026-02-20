package org.apache.ignite.internal.cluster.management;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClusterStateSerializationFactory implements MessageSerializationFactory<ClusterState> {
    private final CmgMessagesFactory messageFactory;

    public ClusterStateSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClusterState> createDeserializer() {
        return new ClusterStateDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClusterState> createSerializer() {
        return ClusterStateSerializer.INSTANCE;
    }
}
