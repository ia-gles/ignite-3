package org.apache.ignite.internal.metastorage.command;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class EvictIdempotentCommandsCacheCommandSerializationFactory implements MessageSerializationFactory<EvictIdempotentCommandsCacheCommand> {
    private final MetaStorageCommandsFactory messageFactory;

    public EvictIdempotentCommandsCacheCommandSerializationFactory(
            MetaStorageCommandsFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<EvictIdempotentCommandsCacheCommand> createDeserializer() {
        return new EvictIdempotentCommandsCacheCommandDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<EvictIdempotentCommandsCacheCommand> createSerializer() {
        return EvictIdempotentCommandsCacheCommandSerializer.INSTANCE;
    }
}
