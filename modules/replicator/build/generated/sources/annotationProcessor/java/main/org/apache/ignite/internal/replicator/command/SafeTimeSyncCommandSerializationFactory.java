package org.apache.ignite.internal.replicator.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.replicator.message.ReplicaMessagesFactory;

public class SafeTimeSyncCommandSerializationFactory implements MessageSerializationFactory<SafeTimeSyncCommand> {
    private final ReplicaMessagesFactory messageFactory;

    public SafeTimeSyncCommandSerializationFactory(ReplicaMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SafeTimeSyncCommand> createDeserializer() {
        return new SafeTimeSyncCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SafeTimeSyncCommand> createSerializer() {
        return SafeTimeSyncCommandSerializer.INSTANCE;
    }
}
