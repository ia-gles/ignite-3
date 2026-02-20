package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Class;
import java.lang.Override;
import java.util.List;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class CatalogCompactionMinimumTimesResponseDeserializer implements MessageDeserializer<CatalogCompactionMinimumTimesResponse> {
    private final CatalogCompactionMinimumTimesResponseBuilder msg;

    CatalogCompactionMinimumTimesResponseDeserializer(
            CatalogCompactionMessagesFactory messageFactory) {
        this.msg = messageFactory.catalogCompactionMinimumTimesResponse();
    }

    @Override
    public Class<CatalogCompactionMinimumTimesResponse> klass() {
        return CatalogCompactionMinimumTimesResponse.class;
    }

    @Override
    public CatalogCompactionMinimumTimesResponse getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                long tmp = reader.readLong("activeTxMinimumRequiredTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.activeTxMinimumRequiredTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                long tmp = reader.readLong("minimumRequiredTime");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.minimumRequiredTime(tmp);
                reader.incrementState();
            }
            // Falls through
            case 2: {
                List<AvailablePartitionsMessage> tmp = reader.readList("partitions", MessageCollectionItemType.MSG);

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitions(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CatalogCompactionMinimumTimesResponse.class);
    }
}
