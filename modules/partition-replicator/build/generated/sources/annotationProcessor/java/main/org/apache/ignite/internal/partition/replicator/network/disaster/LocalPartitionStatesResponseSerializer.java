package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalPartitionStatesResponseSerializer implements MessageSerializer<LocalPartitionStatesResponse> {
    public static final LocalPartitionStatesResponseSerializer INSTANCE;

    static {
        INSTANCE = new LocalPartitionStatesResponseSerializer();
    }

    private LocalPartitionStatesResponseSerializer() {
    }

    @Override
    public boolean writeMessage(LocalPartitionStatesResponse msg, MessageWriter writer) throws
            MessageMappingException {
        LocalPartitionStatesResponseImpl message = (LocalPartitionStatesResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("states", message.states(), MessageCollectionItemType.MSG);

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
