package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class TransferLeaderRequestSerializer implements MessageSerializer<CliRequests.TransferLeaderRequest> {
    public static final TransferLeaderRequestSerializer INSTANCE;

    static {
        INSTANCE = new TransferLeaderRequestSerializer();
    }

    private TransferLeaderRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.TransferLeaderRequest msg, MessageWriter writer) throws
            MessageMappingException {
        TransferLeaderRequestImpl message = (TransferLeaderRequestImpl) msg;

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
