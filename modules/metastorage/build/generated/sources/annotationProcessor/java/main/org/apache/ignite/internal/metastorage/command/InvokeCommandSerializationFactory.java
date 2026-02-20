package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class InvokeCommandSerializationFactory implements MessageSerializationFactory<InvokeCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public InvokeCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<InvokeCommand> createDeserializer() {
        return new InvokeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<InvokeCommand> createSerializer() {
        return InvokeCommandSerializer.INSTANCE;
    }
}
