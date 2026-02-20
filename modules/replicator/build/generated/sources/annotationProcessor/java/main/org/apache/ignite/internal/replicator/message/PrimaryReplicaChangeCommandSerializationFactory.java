package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class PrimaryReplicaChangeCommandSerializationFactory implements MessageSerializationFactory<PrimaryReplicaChangeCommand> {
    private final ReplicaMessagesFactory messageFactory;

    public PrimaryReplicaChangeCommandSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PrimaryReplicaChangeCommand> createDeserializer() {
        return new PrimaryReplicaChangeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PrimaryReplicaChangeCommand> createSerializer() {
        return PrimaryReplicaChangeCommandSerializer.INSTANCE;
    }
}
