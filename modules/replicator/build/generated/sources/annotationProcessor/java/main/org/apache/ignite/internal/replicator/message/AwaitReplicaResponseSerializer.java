package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class AwaitReplicaResponseSerializer implements MessageSerializer<AwaitReplicaResponse> {
    public static final AwaitReplicaResponseSerializer INSTANCE;

    static {
        INSTANCE = new AwaitReplicaResponseSerializer();
    }

    private AwaitReplicaResponseSerializer() {
    }

    @Override
    public boolean writeMessage(AwaitReplicaResponse msg, MessageWriter writer) throws
            MessageMappingException {
        AwaitReplicaResponseImpl message = (AwaitReplicaResponseImpl) msg;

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
