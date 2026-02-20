package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalTablePartitionStateMessageSerializer implements MessageSerializer<LocalTablePartitionStateMessage> {
    public static final LocalTablePartitionStateMessageSerializer INSTANCE;

    static {
        INSTANCE = new LocalTablePartitionStateMessageSerializer();
    }

    private LocalTablePartitionStateMessageSerializer() {
    }

    @Override
    public boolean writeMessage(LocalTablePartitionStateMessage msg, MessageWriter writer) throws
            MessageMappingException {
        LocalTablePartitionStateMessageImpl message = (LocalTablePartitionStateMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMap("tablePartitionIdToEstimatedRowsMap", message.tablePartitionIdToEstimatedRowsMap(), MessageCollectionItemType.MSG, MessageCollectionItemType.LONG);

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
