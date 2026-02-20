package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ErrorResponseSerializer implements MessageSerializer<RpcRequests.ErrorResponse> {
    public static final ErrorResponseSerializer INSTANCE;

    static {
        INSTANCE = new ErrorResponseSerializer();
    }

    private ErrorResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.ErrorResponse msg, MessageWriter writer) throws
            MessageMappingException {
        ErrorResponseImpl message = (ErrorResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeInt("errorCode", message.errorCode());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("errorMsg", message.errorMsg());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeString("leaderId", message.leaderId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeBoxedLong("maxObservableSafeTimeViolatedValue", message.maxObservableSafeTimeViolatedValue());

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
