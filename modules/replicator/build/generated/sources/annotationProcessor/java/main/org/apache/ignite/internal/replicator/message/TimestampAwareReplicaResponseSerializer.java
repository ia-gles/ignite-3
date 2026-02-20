package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TimestampAwareReplicaResponseSerializer implements MessageSerializer<TimestampAwareReplicaResponse> {
    public static final TimestampAwareReplicaResponseSerializer INSTANCE;

    static {
        INSTANCE = new TimestampAwareReplicaResponseSerializer();
    }

    private TimestampAwareReplicaResponseSerializer() {
    }

    @Override
    public boolean writeMessage(TimestampAwareReplicaResponse msg, MessageWriter writer) throws
            MessageMappingException {
        TimestampAwareReplicaResponseImpl message = (TimestampAwareReplicaResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("resultByteArray", message.resultByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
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
