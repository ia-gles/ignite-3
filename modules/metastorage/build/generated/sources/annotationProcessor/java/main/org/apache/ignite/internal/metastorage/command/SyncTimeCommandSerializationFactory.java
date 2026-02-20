package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class SyncTimeCommandSerializationFactory implements MessageSerializationFactory<SyncTimeCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public SyncTimeCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<SyncTimeCommand> createDeserializer() {
        return new SyncTimeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<SyncTimeCommand> createSerializer() {
        return SyncTimeCommandSerializer.INSTANCE;
    }
}
