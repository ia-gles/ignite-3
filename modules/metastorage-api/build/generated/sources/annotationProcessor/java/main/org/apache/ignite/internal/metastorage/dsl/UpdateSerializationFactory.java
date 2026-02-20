package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class UpdateSerializationFactory implements MessageSerializationFactory<Update> {
    private final MetaStorageMessagesFactory messageFactory;

    public UpdateSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<Update> createDeserializer() {
        return new UpdateDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<Update> createSerializer() {
        return UpdateSerializer.INSTANCE;
    }
}
