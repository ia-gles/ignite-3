package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class AwaitReplicaRequestSerializationFactory implements MessageSerializationFactory<AwaitReplicaRequest> {
    private final ReplicaMessagesFactory messageFactory;

    public AwaitReplicaRequestSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<AwaitReplicaRequest> createDeserializer() {
        return new AwaitReplicaRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<AwaitReplicaRequest> createSerializer() {
        return AwaitReplicaRequestSerializer.INSTANCE;
    }
}
