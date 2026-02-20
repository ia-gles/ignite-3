package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CatalogCompactionMinimumTimesRequestDeserializer implements MessageDeserializer<CatalogCompactionMinimumTimesRequest> {
    private final CatalogCompactionMinimumTimesRequestBuilder msg;

    CatalogCompactionMinimumTimesRequestDeserializer(
            CatalogCompactionMessagesFactory messageFactory) {
        this.msg = messageFactory.catalogCompactionMinimumTimesRequest();
    }

    @Override
    public Class<CatalogCompactionMinimumTimesRequest> klass() {
        return CatalogCompactionMinimumTimesRequest.class;
    }

    @Override
    public CatalogCompactionMinimumTimesRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(CatalogCompactionMinimumTimesRequest.class);
    }
}
