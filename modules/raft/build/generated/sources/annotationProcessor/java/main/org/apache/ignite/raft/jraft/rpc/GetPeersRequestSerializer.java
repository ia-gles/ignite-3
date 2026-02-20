package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetPeersRequestSerializer implements MessageSerializer<CliRequests.GetPeersRequest> {
    public static final GetPeersRequestSerializer INSTANCE;

    static {
        INSTANCE = new GetPeersRequestSerializer();
    }

    private GetPeersRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.GetPeersRequest msg, MessageWriter writer) throws
            MessageMappingException {
        GetPeersRequestImpl message = (GetPeersRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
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
                boolean written = writer.writeString("leaderId", message.leaderId());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeBoolean("onlyAlive", message.onlyAlive());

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
