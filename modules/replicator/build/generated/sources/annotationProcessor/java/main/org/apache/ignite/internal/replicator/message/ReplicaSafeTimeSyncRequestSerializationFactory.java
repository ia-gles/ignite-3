package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class ReplicaSafeTimeSyncRequestSerializationFactory implements MessageSerializationFactory<ReplicaSafeTimeSyncRequest> {
    private final ReplicaMessagesFactory messageFactory;

    public ReplicaSafeTimeSyncRequestSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<ReplicaSafeTimeSyncRequest> createDeserializer() {
        return new ReplicaSafeTimeSyncRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<ReplicaSafeTimeSyncRequest> createSerializer() {
        return ReplicaSafeTimeSyncRequestSerializer.INSTANCE;
    }
}
