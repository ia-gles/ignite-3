package org.apache.ignite.internal.partition.replicator.network.replication;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetEstimatedSizeRequestSerializer implements MessageSerializer<GetEstimatedSizeRequest> {
    public static final GetEstimatedSizeRequestSerializer INSTANCE;

    static {
        INSTANCE = new GetEstimatedSizeRequestSerializer();
    }

    private GetEstimatedSizeRequestSerializer() {
    }

    @Override
    public boolean writeMessage(GetEstimatedSizeRequest msg, MessageWriter writer) throws
            MessageMappingException {
        GetEstimatedSizeRequestImpl message = (GetEstimatedSizeRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoxedLong("enlistmentConsistencyToken", message.enlistmentConsistencyToken());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeMessage("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeInt("tableId", message.tableId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeHybridTimestamp("timestamp", message.timestamp());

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
