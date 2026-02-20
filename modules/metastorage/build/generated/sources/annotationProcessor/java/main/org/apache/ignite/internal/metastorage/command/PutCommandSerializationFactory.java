package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class PutCommandSerializationFactory implements MessageSerializationFactory<PutCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public PutCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<PutCommand> createDeserializer() {
        return new PutCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<PutCommand> createSerializer() {
        return PutCommandSerializer.INSTANCE;
    }
}
