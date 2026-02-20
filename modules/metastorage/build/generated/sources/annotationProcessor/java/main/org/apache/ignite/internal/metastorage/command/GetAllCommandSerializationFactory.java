package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetAllCommandSerializationFactory implements MessageSerializationFactory<GetAllCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetAllCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetAllCommand> createDeserializer() {
        return new GetAllCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetAllCommand> createSerializer() {
        return GetAllCommandSerializer.INSTANCE;
    }
}
