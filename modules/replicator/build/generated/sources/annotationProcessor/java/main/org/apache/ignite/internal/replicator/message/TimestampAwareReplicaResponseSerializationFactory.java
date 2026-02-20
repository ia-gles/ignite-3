package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class TimestampAwareReplicaResponseSerializationFactory implements MessageSerializationFactory<TimestampAwareReplicaResponse> {
    private final ReplicaMessagesFactory messageFactory;

    public TimestampAwareReplicaResponseSerializationFactory(
            ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<TimestampAwareReplicaResponse> createDeserializer() {
        return new TimestampAwareReplicaResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<TimestampAwareReplicaResponse> createSerializer() {
        return TimestampAwareReplicaResponseSerializer.INSTANCE;
    }
}
