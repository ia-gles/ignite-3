package org.apache.ignite.internal.metastorage.dsl;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class IifSerializationFactory implements MessageSerializationFactory<Iif> {
    private final MetaStorageMessagesFactory messageFactory;

    public IifSerializationFactory(MetaStorageMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<Iif> createDeserializer() {
        return new IifDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<Iif> createSerializer() {
        return IifSerializer.INSTANCE;
    }
}
