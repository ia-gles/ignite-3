package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ErrorReplicaResponseSerializationFactory implements MessageSerializationFactory<ErrorReplicaResponse> {
    private final ReplicaMessagesFactory messageFactory;

    public ErrorReplicaResponseSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ErrorReplicaResponse> createDeserializer() {
        return new ErrorReplicaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ErrorReplicaResponse> createSerializer() {
        return ErrorReplicaResponseSerializer.INSTANCE;
    }
}
