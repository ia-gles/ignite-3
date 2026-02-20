package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CatalogCompactionPrepareUpdateTxBeginTimeMessageDeserializer implements MessageDeserializer<CatalogCompactionPrepareUpdateTxBeginTimeMessage> {
    private final CatalogCompactionPrepareUpdateTxBeginTimeMessageBuilder msg;

    CatalogCompactionPrepareUpdateTxBeginTimeMessageDeserializer(
            CatalogCompactionMessagesFactory messageFactory) {
        this.msg = messageFactory.catalogCompactionPrepareUpdateTxBeginTimeMessage();
    }

    @Override
    public Class<CatalogCompactionPrepareUpdateTxBeginTimeMessage> klass() {
        return CatalogCompactionPrepareUpdateTxBeginTimeMessage.class;
    }

    @Override
    public CatalogCompactionPrepareUpdateTxBeginTimeMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("timestamp");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.timestamp(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CatalogCompactionPrepareUpdateTxBeginTimeMessage.class);
    }
}
