package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistry;
import org.apache.ignite.internal.network.serialization.MessageSerializationRegistryInitializer;

public class CatalogCompactionMessagesSerializationRegistryInitializer implements MessageSerializationRegistryInitializer {
    @Override
    public void registerFactories(MessageSerializationRegistry registry) {
        var messageFactory = new CatalogCompactionMessagesFactory();

        registry.registerFactory(AvailablePartitionsMessageImpl.GROUP_TYPE, AvailablePartitionsMessageImpl.TYPE, new AvailablePartitionsMessageSerializationFactory(messageFactory));
        registry.registerFactory(CatalogCompactionMinimumTimesRequestImpl.GROUP_TYPE, CatalogCompactionMinimumTimesRequestImpl.TYPE, new CatalogCompactionMinimumTimesRequestSerializationFactory(messageFactory));
        registry.registerFactory(CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl.GROUP_TYPE, CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl.TYPE, new CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializationFactory(messageFactory));
        registry.registerFactory(CatalogCompactionMinimumTimesResponseImpl.GROUP_TYPE, CatalogCompactionMinimumTimesResponseImpl.TYPE, new CatalogCompactionMinimumTimesResponseSerializationFactory(messageFactory));
    }
}
