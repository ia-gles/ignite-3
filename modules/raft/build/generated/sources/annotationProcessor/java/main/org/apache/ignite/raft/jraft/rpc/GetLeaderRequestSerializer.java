package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetLeaderRequestSerializer implements MessageSerializer<CliRequests.GetLeaderRequest> {
    public static final GetLeaderRequestSerializer INSTANCE;

    static {
        INSTANCE = new GetLeaderRequestSerializer();
    }

    private GetLeaderRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.GetLeaderRequest msg, MessageWriter writer) throws
            MessageMappingException {
        GetLeaderRequestImpl message = (GetLeaderRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeString("groupId", message.groupId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("peerId", message.peerId());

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
