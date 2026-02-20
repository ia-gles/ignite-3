package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetFileResponseSerializer implements MessageSerializer<RpcRequests.GetFileResponse> {
    public static final GetFileResponseSerializer INSTANCE;

    static {
        INSTANCE = new GetFileResponseSerializer();
    }

    private GetFileResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.GetFileResponse msg, MessageWriter writer) throws
            MessageMappingException {
        GetFileResponseImpl message = (GetFileResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 3)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteBuffer("data", message.data());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoolean("eof", message.eof());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeLong("readSize", message.readSize());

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
