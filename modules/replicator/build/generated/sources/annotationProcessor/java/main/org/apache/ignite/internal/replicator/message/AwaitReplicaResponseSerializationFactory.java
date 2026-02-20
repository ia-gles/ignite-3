package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class AwaitReplicaResponseSerializationFactory implements MessageSerializationFactory<AwaitReplicaResponse> {
    private final ReplicaMessagesFactory messageFactory;

    public AwaitReplicaResponseSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<AwaitReplicaResponse> createDeserializer() {
        return new AwaitReplicaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<AwaitReplicaResponse> createSerializer() {
        return AwaitReplicaResponseSerializer.INSTANCE;
    }
}
