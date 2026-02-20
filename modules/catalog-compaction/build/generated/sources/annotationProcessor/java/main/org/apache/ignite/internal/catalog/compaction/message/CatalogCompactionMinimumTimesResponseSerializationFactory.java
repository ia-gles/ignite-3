package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CatalogCompactionMinimumTimesResponseSerializationFactory implements MessageSerializationFactory<CatalogCompactionMinimumTimesResponse> {
    private final CatalogCompactionMessagesFactory messageFactory;

    public CatalogCompactionMinimumTimesResponseSerializationFactory(
            CatalogCompactionMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CatalogCompactionMinimumTimesResponse> createDeserializer() {
        return new CatalogCompactionMinimumTimesResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CatalogCompactionMinimumTimesResponse> createSerializer() {
        return CatalogCompactionMinimumTimesResponseSerializer.INSTANCE;
    }
}
