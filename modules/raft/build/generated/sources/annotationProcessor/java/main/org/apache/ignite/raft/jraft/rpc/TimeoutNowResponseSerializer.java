package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TimeoutNowResponseSerializer implements MessageSerializer<RpcRequests.TimeoutNowResponse> {
    public static final TimeoutNowResponseSerializer INSTANCE;

    static {
        INSTANCE = new TimeoutNowResponseSerializer();
    }

    private TimeoutNowResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.TimeoutNowResponse msg, MessageWriter writer) throws
            MessageMappingException {
        TimeoutNowResponseImpl message = (TimeoutNowResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("success", message.success());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("term", message.term());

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
