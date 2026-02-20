package org.apache.ignite.internal.replicator.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ErrorReplicaResponseSerializer implements MessageSerializer<ErrorReplicaResponse> {
    public static final ErrorReplicaResponseSerializer INSTANCE;

    static {
        INSTANCE = new ErrorReplicaResponseSerializer();
    }

    private ErrorReplicaResponseSerializer() {
    }

    @Override
    public boolean writeMessage(ErrorReplicaResponse msg, MessageWriter writer) throws
            MessageMappingException {
        ErrorReplicaResponseImpl message = (ErrorReplicaResponseImpl) msg;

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
                boolean written = writer.writeByteArray("throwableByteArray", message.throwableByteArray());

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
