package org.apache.ignite.internal.partition.replicator.network.disaster;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LocalPartitionStateMessageSerializer implements MessageSerializer<LocalPartitionStateMessage> {
    public static final LocalPartitionStateMessageSerializer INSTANCE;

    static {
        INSTANCE = new LocalPartitionStateMessageSerializer();
    }

    private LocalPartitionStateMessageSerializer() {
    }

    @Override
    public boolean writeMessage(LocalPartitionStateMessage msg, MessageWriter writer) throws
            MessageMappingException {
        LocalPartitionStateMessageImpl message = (LocalPartitionStateMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 5)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("estimatedRows", message.estimatedRows());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("logIndex", message.logIndex());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeMessage("partitionId", message.partitionId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                int idShifted = message.state() == null ? 0 : message.state().id() + 1;
                        boolean written = writer.writeInt("state", idShifted);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeMessage("zonePartitionId", message.zonePartitionId());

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
