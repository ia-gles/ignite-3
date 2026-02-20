package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class RemoveCommandSerializationFactory implements MessageSerializationFactory<RemoveCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public RemoveCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RemoveCommand> createDeserializer() {
        return new RemoveCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RemoveCommand> createSerializer() {
        return RemoveCommandSerializer.INSTANCE;
    }
}
