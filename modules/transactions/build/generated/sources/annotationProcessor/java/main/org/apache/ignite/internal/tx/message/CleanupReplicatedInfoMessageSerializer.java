package org.apache.ignite.internal.tx.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class CleanupReplicatedInfoMessageSerializer implements MessageSerializer<CleanupReplicatedInfoMessage> {
    public static final CleanupReplicatedInfoMessageSerializer INSTANCE;

    static {
        INSTANCE = new CleanupReplicatedInfoMessageSerializer();
    }

    private CleanupReplicatedInfoMessageSerializer() {
    }

    @Override
    public boolean writeMessage(CleanupReplicatedInfoMessage msg, MessageWriter writer) throws
            MessageMappingException {
        CleanupReplicatedInfoMessageImpl message = (CleanupReplicatedInfoMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("partitions", message.partitions(), MessageCollectionItemType.MSG);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeUuid("txId", message.txId());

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
