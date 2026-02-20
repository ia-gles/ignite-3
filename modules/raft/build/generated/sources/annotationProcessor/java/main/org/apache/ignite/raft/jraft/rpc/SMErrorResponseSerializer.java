package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SMErrorResponseSerializer implements MessageSerializer<RpcRequests.SMErrorResponse> {
    public static final SMErrorResponseSerializer INSTANCE;

    static {
        INSTANCE = new SMErrorResponseSerializer();
    }

    private SMErrorResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.SMErrorResponse msg, MessageWriter writer) throws
            MessageMappingException {
        SMErrorResponseImpl message = (SMErrorResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("errorByteArray", message.errorByteArray());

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
