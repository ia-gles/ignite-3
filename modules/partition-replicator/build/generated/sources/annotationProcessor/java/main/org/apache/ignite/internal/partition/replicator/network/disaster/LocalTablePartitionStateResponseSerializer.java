package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalTablePartitionStateResponseSerializer implements MessageSerializer<LocalTablePartitionStateResponse> {
    public static final LocalTablePartitionStateResponseSerializer INSTANCE;

    static {
        INSTANCE = new LocalTablePartitionStateResponseSerializer();
    }

    private LocalTablePartitionStateResponseSerializer() {
    }

    @Override
    public boolean writeMessage(LocalTablePartitionStateResponse msg, MessageWriter writer) throws
            MessageMappingException {
        LocalTablePartitionStateResponseImpl message = (LocalTablePartitionStateResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("states", message.states(), MessageCollectionItemType.MSG);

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
