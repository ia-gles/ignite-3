package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReplicaResponseSerializer implements MessageSerializer<ReplicaResponse> {
    public static final ReplicaResponseSerializer INSTANCE;

    static {
        INSTANCE = new ReplicaResponseSerializer();
    }

    private ReplicaResponseSerializer() {
    }

    @Override
    public boolean writeMessage(ReplicaResponse msg, MessageWriter writer) throws
            MessageMappingException {
        ReplicaResponseImpl message = (ReplicaResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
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
        }

        return true;
    }
}
