package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetPeersResponseSerializer implements MessageSerializer<CliRequests.GetPeersResponse> {
    public static final GetPeersResponseSerializer INSTANCE;

    static {
        INSTANCE = new GetPeersResponseSerializer();
    }

    private GetPeersResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.GetPeersResponse msg, MessageWriter writer) throws
            MessageMappingException {
        GetPeersResponseImpl message = (GetPeersResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeCollection("learnersList", message.learnersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeCollection("peersList", message.peersList(), MessageCollectionItemType.STRING);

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
