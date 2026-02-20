package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class PutAllCommandSerializationFactory implements MessageSerializationFactory<PutAllCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public PutAllCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PutAllCommand> createDeserializer() {
        return new PutAllCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PutAllCommand> createSerializer() {
        return PutAllCommandSerializer.INSTANCE;
    }
}
