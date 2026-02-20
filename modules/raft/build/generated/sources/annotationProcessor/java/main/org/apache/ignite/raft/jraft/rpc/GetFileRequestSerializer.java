package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class GetFileRequestSerializer implements MessageSerializer<RpcRequests.GetFileRequest> {
    public static final GetFileRequestSerializer INSTANCE;

    static {
        INSTANCE = new GetFileRequestSerializer();
    }

    private GetFileRequestSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.GetFileRequest msg, MessageWriter writer) throws
            MessageMappingException {
        GetFileRequestImpl message = (GetFileRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 5)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("count", message.count());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("filename", message.filename());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeLong("offset", message.offset());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeBoolean("readPartly", message.readPartly());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeLong("readerId", message.readerId());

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
