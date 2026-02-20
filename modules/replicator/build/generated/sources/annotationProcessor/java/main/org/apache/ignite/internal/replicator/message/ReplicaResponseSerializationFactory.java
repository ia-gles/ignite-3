package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReplicaResponseSerializationFactory implements MessageSerializationFactory<ReplicaResponse> {
    private final ReplicaMessagesFactory messageFactory;

    public ReplicaResponseSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReplicaResponse> createDeserializer() {
        return new ReplicaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReplicaResponse> createSerializer() {
        return ReplicaResponseSerializer.INSTANCE;
    }
}
