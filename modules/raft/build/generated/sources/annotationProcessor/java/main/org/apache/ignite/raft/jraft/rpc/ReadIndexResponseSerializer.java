package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadIndexResponseSerializer implements MessageSerializer<RpcRequests.ReadIndexResponse> {
    public static final ReadIndexResponseSerializer INSTANCE;

    static {
        INSTANCE = new ReadIndexResponseSerializer();
    }

    private ReadIndexResponseSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.ReadIndexResponse msg, MessageWriter writer) throws
            MessageMappingException {
        ReadIndexResponseImpl message = (ReadIndexResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeLong("index", message.index());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoolean("success", message.success());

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
