package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class RequestVoteResponseSerializer implements MessageSerializer<RpcRequests.RequestVoteResponse> {
    public static final RequestVoteResponseSerializer INSTANCE;

    static {
        INSTANCE = new RequestVoteResponseSerializer();
    }

    private RequestVoteResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.RequestVoteResponse msg, MessageWriter writer) throws
            MessageMappingException {
        RequestVoteResponseImpl message = (RequestVoteResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeBoolean("granted", message.granted());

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
