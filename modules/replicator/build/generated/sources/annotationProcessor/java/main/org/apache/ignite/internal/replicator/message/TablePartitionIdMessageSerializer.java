package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TablePartitionIdMessageSerializer implements MessageSerializer<TablePartitionIdMessage> {
    public static final TablePartitionIdMessageSerializer INSTANCE;

    static {
        INSTANCE = new TablePartitionIdMessageSerializer();
    }

    private TablePartitionIdMessageSerializer() {
    }

    @Override
    public boolean writeMessage(TablePartitionIdMessage msg, MessageWriter writer) throws
            MessageMappingException {
        TablePartitionIdMessageImpl message = (TablePartitionIdMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("partitionId", message.partitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeInt("tableId", message.tableId());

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
