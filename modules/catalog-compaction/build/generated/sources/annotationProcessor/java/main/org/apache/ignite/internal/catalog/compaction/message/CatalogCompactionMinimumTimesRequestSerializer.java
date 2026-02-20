package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CatalogCompactionMinimumTimesRequestSerializer implements MessageSerializer<CatalogCompactionMinimumTimesRequest> {
    public static final CatalogCompactionMinimumTimesRequestSerializer INSTANCE;

    static {
        INSTANCE = new CatalogCompactionMinimumTimesRequestSerializer();
    }

    private CatalogCompactionMinimumTimesRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CatalogCompactionMinimumTimesRequest msg, MessageWriter writer)
            throws MessageMappingException {
        CatalogCompactionMinimumTimesRequestImpl message = (CatalogCompactionMinimumTimesRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
