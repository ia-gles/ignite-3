package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class MultiInvokeCommandSerializationFactory implements MessageSerializationFactory<MultiInvokeCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public MultiInvokeCommandSerializationFactory(MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<MultiInvokeCommand> createDeserializer() {
        return new MultiInvokeCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<MultiInvokeCommand> createSerializer() {
        return MultiInvokeCommandSerializer.INSTANCE;
    }
}
