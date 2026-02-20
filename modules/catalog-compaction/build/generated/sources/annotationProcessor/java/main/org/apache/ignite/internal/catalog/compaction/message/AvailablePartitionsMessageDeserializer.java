package org.apache.ignite.internal.catalog.compaction.message;

import java.lang.Class;
import java.lang.Override;
import java.util.BitSet;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;

class AvailablePartitionsMessageDeserializer implements MessageDeserializer<AvailablePartitionsMessage> {
    private final AvailablePartitionsMessageBuilder msg;

    AvailablePartitionsMessageDeserializer(CatalogCompactionMessagesFactory messageFactory) {
        this.msg = messageFactory.availablePartitionsMessage();
    }

    @Override
    public Class<AvailablePartitionsMessage> klass() {
        return AvailablePartitionsMessage.class;
    }

    @Override
    public AvailablePartitionsMessage getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                BitSet tmp = reader.readBitSet("partitions");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.partitions(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                int tmp = reader.readInt("tableId");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.tableId(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(AvailablePartitionsMessage.class);
    }
}
