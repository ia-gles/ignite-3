package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetCurrentRevisionsCommandSerializationFactory implements MessageSerializationFactory<GetCurrentRevisionsCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetCurrentRevisionsCommandSerializationFactory(
            MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetCurrentRevisionsCommand> createDeserializer() {
        return new GetCurrentRevisionsCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetCurrentRevisionsCommand> createSerializer() {
        return GetCurrentRevisionsCommandSerializer.INSTANCE;
    }
}
