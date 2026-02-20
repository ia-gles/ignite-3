package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class RemoveAllCommandSerializationFactory implements MessageSerializationFactory<RemoveAllCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public RemoveAllCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RemoveAllCommand> createDeserializer() {
        return new RemoveAllCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RemoveAllCommand> createSerializer() {
        return RemoveAllCommandSerializer.INSTANCE;
    }
}
