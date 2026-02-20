package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class GetChecksumCommandSerializationFactory implements MessageSerializationFactory<GetChecksumCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public GetChecksumCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<GetChecksumCommand> createDeserializer() {
        return new GetChecksumCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<GetChecksumCommand> createSerializer() {
        return GetChecksumCommandSerializer.INSTANCE;
    }
}
