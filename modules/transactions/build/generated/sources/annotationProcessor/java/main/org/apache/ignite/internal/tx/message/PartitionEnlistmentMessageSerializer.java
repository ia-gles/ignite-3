package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class PartitionEnlistmentMessageSerializer implements MessageSerializer<PartitionEnlistmentMessage> {
    public static final PartitionEnlistmentMessageSerializer INSTANCE;

    static {
        INSTANCE = new PartitionEnlistmentMessageSerializer();
    }

    private PartitionEnlistmentMessageSerializer() {
    }

    @Override
    public boolean writeMessage(PartitionEnlistmentMessage msg, MessageWriter writer) throws
            MessageMappingException {
        PartitionEnlistmentMessageImpl message = (PartitionEnlistmentMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("primaryConsistentId", message.primaryConsistentId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeSet("tableIds", message.tableIds(), MessageCollectionItemType.INT);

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
