package org.apache.ignite.internal.metastorage;

import java.lang.Override;
import org.apache.ignite.internal.metastorage.dsl.MetaStorageMessagesFactory;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CommandIdSerializationFactory implements MessageSerializationFactory<CommandId> {
    private final MetaStorageMessagesFactory messageFactory;

    public CommandIdSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CommandId> createDeserializer() {
        return new CommandIdDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CommandId> createSerializer() {
        return CommandIdSerializer.INSTANCE;
    }
}
