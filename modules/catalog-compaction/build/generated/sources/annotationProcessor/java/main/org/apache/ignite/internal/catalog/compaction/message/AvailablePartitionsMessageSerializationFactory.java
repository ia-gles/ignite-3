package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class AvailablePartitionsMessageSerializationFactory implements MessageSerializationFactory<AvailablePartitionsMessage> {
    private final CatalogCompactionMessagesFactory messageFactory;

    public AvailablePartitionsMessageSerializationFactory(
            CatalogCompactionMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<AvailablePartitionsMessage> createDeserializer() {
        return new AvailablePartitionsMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<AvailablePartitionsMessage> createSerializer() {
        return AvailablePartitionsMessageSerializer.INSTANCE;
    }
}
