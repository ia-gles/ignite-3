package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class RemoveByPrefixCommandSerializationFactory implements MessageSerializationFactory<RemoveByPrefixCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public RemoveByPrefixCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RemoveByPrefixCommand> createDeserializer() {
        return new RemoveByPrefixCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RemoveByPrefixCommand> createSerializer() {
        return RemoveByPrefixCommandSerializer.INSTANCE;
    }
}
