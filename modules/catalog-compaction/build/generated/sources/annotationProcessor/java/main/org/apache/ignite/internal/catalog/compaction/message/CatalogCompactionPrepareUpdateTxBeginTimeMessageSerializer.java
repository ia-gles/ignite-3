package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer implements MessageSerializer<CatalogCompactionPrepareUpdateTxBeginTimeMessage> {
    public static final CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer INSTANCE;

    static {
        INSTANCE = new CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer();
    }

    private CatalogCompactionPrepareUpdateTxBeginTimeMessageSerializer() {
    }

    @Override
    public boolean writeMessage(CatalogCompactionPrepareUpdateTxBeginTimeMessage msg,
            MessageWriter writer) throws MessageMappingException {
        CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl message = (CatalogCompactionPrepareUpdateTxBeginTimeMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("timestamp", message.timestamp());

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
