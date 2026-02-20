package org.apache.ignite.internal.cluster.management;

import java.lang.Override;
import org.apache.ignite.internal.cluster.management.network.messages.CmgMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ClusterTagSerializationFactory implements MessageSerializationFactory<ClusterTag> {
    private final CmgMessagesFactory messageFactory;

    public ClusterTagSerializationFactory(CmgMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ClusterTag> createDeserializer() {
        return new ClusterTagDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ClusterTag> createSerializer() {
        return ClusterTagSerializer.INSTANCE;
    }
}
