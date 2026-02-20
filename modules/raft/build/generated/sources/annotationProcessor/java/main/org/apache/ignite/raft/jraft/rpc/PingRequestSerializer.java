package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class PingRequestSerializer implements MessageSerializer<RpcRequests.PingRequest> {
    public static final PingRequestSerializer INSTANCE;

    static {
        INSTANCE = new PingRequestSerializer();
    }

    private PingRequestSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.PingRequest msg, MessageWriter writer) throws
            MessageMappingException {
        PingRequestImpl message = (PingRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 1)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("sendTimestamp", message.sendTimestamp());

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
