package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalPartitionStatesRequestSerializer implements MessageSerializer<LocalPartitionStatesRequest> {
    public static final LocalPartitionStatesRequestSerializer INSTANCE;

    static {
        INSTANCE = new LocalPartitionStatesRequestSerializer();
    }

    private LocalPartitionStatesRequestSerializer() {
    }

    @Override
    public boolean writeMessage(LocalPartitionStatesRequest msg, MessageWriter writer) throws
            MessageMappingException {
        LocalPartitionStatesRequestImpl message = (LocalPartitionStatesRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("catalogVersion", message.catalogVersion());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeSet("partitionIds", message.partitionIds(), MessageCollectionItemType.INT);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeSet("zoneIds", message.zoneIds(), MessageCollectionItemType.INT);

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
