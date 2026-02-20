package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CompactionCommandSerializationFactory implements MessageSerializationFactory<CompactionCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public CompactionCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CompactionCommand> createDeserializer() {
        return new CompactionCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CompactionCommand> createSerializer() {
        return CompactionCommandSerializer.INSTANCE;
    }
}
