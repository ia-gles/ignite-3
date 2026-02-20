package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalTablePartitionStateRequestSerializer implements MessageSerializer<LocalTablePartitionStateRequest> {
    public static final LocalTablePartitionStateRequestSerializer INSTANCE;

    static {
        INSTANCE = new LocalTablePartitionStateRequestSerializer();
    }

    private LocalTablePartitionStateRequestSerializer() {
    }

    @Override
    public boolean writeMessage(LocalTablePartitionStateRequest msg, MessageWriter writer) throws
            MessageMappingException {
        LocalTablePartitionStateRequestImpl message = (LocalTablePartitionStateRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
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
                boolean written = writer.writeSet("zonePartitionIds", message.zonePartitionIds(), MessageCollectionItemType.MSG);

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
