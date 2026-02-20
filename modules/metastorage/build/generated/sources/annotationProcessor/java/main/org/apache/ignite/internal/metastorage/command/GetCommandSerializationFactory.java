package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetCommandSerializationFactory implements MessageSerializationFactory<GetCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetCommand> createDeserializer() {
        return new GetCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetCommand> createSerializer() {
        return GetCommandSerializer.INSTANCE;
    }
}
