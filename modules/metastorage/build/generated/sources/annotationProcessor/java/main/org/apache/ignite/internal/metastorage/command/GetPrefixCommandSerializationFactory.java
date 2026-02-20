package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetPrefixCommandSerializationFactory implements MessageSerializationFactory<GetPrefixCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetPrefixCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetPrefixCommand> createDeserializer() {
        return new GetPrefixCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetPrefixCommand> createSerializer() {
        return GetPrefixCommandSerializer.INSTANCE;
    }
}
