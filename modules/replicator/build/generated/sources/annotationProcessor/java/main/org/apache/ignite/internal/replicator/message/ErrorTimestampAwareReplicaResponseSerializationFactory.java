package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ErrorTimestampAwareReplicaResponseSerializationFactory implements MessageSerializationFactory<ErrorTimestampAwareReplicaResponse> {
    private final ReplicaMessagesFactory messageFactory;

    public ErrorTimestampAwareReplicaResponseSerializationFactory(
            ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ErrorTimestampAwareReplicaResponse> createDeserializer() {
        return new ErrorTimestampAwareReplicaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ErrorTimestampAwareReplicaResponse> createSerializer() {
        return ErrorTimestampAwareReplicaResponseSerializer.INSTANCE;
    }
}
