package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReplicaSafeTimeSyncRequestSerializer implements MessageSerializer<ReplicaSafeTimeSyncRequest> {
    public static final ReplicaSafeTimeSyncRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReplicaSafeTimeSyncRequestSerializer();
    }

    private ReplicaSafeTimeSyncRequestSerializer() {
    }

    @Override
    public boolean writeMessage(ReplicaSafeTimeSyncRequest msg, MessageWriter writer) throws
            MessageMappingException {
        ReplicaSafeTimeSyncRequestImpl message = (ReplicaSafeTimeSyncRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeMessage("groupId", message.groupId());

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
