package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ReadIndexRequestSerializer implements MessageSerializer<RpcRequests.ReadIndexRequest> {
    public static final ReadIndexRequestSerializer INSTANCE;

    static {
        INSTANCE = new ReadIndexRequestSerializer();
    }

    private ReadIndexRequestSerializer() {
    }

    @Override
    public boolean writeMessage(RpcRequests.ReadIndexRequest msg, MessageWriter writer) throws
            MessageMappingException {
        ReadIndexRequestImpl message = (ReadIndexRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeList("entriesList", message.entriesList(), MessageCollectionItemType.BYTE_BUFFER);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeString("groupId", message.groupId());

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
            case 3: {
                boolean written = writer.writeString("serverId", message.serverId());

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
