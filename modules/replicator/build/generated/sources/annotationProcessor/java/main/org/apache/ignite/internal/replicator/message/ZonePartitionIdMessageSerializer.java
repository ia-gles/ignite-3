package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ZonePartitionIdMessageSerializer implements MessageSerializer<ZonePartitionIdMessage> {
    public static final ZonePartitionIdMessageSerializer INSTANCE;

    static {
        INSTANCE = new ZonePartitionIdMessageSerializer();
    }

    private ZonePartitionIdMessageSerializer() {
    }

    @Override
    public boolean writeMessage(ZonePartitionIdMessage msg, MessageWriter writer) throws
            MessageMappingException {
        ZonePartitionIdMessageImpl message = (ZonePartitionIdMessageImpl) msg;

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
                boolean written = writer.writeInt("zoneId", message.zoneId());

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
