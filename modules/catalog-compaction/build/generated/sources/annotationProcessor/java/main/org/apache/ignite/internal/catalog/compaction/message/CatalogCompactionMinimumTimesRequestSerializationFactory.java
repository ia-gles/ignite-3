package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CatalogCompactionMinimumTimesRequestSerializationFactory implements MessageSerializationFactory<CatalogCompactionMinimumTimesRequest> {
    private final CatalogCompactionMessagesFactory messageFactory;

    public CatalogCompactionMinimumTimesRequestSerializationFactory(
            CatalogCompactionMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CatalogCompactionMinimumTimesRequest> createDeserializer() {
        return new CatalogCompactionMinimumTimesRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CatalogCompactionMinimumTimesRequest> createSerializer() {
        return CatalogCompactionMinimumTimesRequestSerializer.INSTANCE;
    }
}
