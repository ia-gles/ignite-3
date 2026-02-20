package org.apache.ignite.internal.partition.replicator.network.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class HasDataRequestSerializer implements MessageSerializer<HasDataRequest> {
    public static final HasDataRequestSerializer INSTANCE;

    static {
        INSTANCE = new HasDataRequestSerializer();
    }

    private HasDataRequestSerializer() {
    }

    @Override
    public boolean writeMessage(HasDataRequest msg, MessageWriter writer) throws
            MessageMappingException {
        HasDataRequestImpl message = (HasDataRequestImpl) msg;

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
