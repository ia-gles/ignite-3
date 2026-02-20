package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;

public class CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializationFactory implements MessageSerializationFactory<CatalogCompactionPrepareUpdateTxBeginTimeMessage> {
    private final CatalogCompactionMessagesFactory messageFactory;

    public CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializationFactory(
            CatalogCompactionMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CatalogCompactionPrepareUpdateTxBeginTimeMessage> createDeserializer(
            ) {
        return new CatalogCompactionPrepareUpdateTxBeginTimeMessageDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CatalogCompactionPrepareUpdateTxBeginTimeMessage> createSerializer() {
        return CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer.INSTANCE;
    }
}
