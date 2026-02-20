package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetLeaderResponseSerializer implements MessageSerializer<CliRequests.GetLeaderResponse> {
    public static final GetLeaderResponseSerializer INSTANCE;

    static {
        INSTANCE = new GetLeaderResponseSerializer();
    }

    private GetLeaderResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.GetLeaderResponse msg, MessageWriter writer) throws
            MessageMappingException {
        GetLeaderResponseImpl message = (GetLeaderResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("currentTerm", message.currentTerm());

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
        }

        return true;
    }
}
