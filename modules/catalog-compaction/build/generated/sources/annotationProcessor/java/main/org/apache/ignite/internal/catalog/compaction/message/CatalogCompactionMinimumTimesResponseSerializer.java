package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CatalogCompactionMinimumTimesResponseSerializer implements MessageSerializer<CatalogCompactionMinimumTimesResponse> {
    public static final CatalogCompactionMinimumTimesResponseSerializer INSTANCE;

    static {
        INSTANCE = new CatalogCompactionMinimumTimesResponseSerializer();
    }

    private CatalogCompactionMinimumTimesResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CatalogCompactionMinimumTimesResponse msg, MessageWriter writer)
            throws MessageMappingException {
        CatalogCompactionMinimumTimesResponseImpl message = (CatalogCompactionMinimumTimesResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("activeTxMinimumRequiredTime", message.activeTxMinimumRequiredTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("minimumRequiredTime", message.minimumRequiredTime());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeList("partitions", message.partitions(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
        }

        return true;
    }
}
