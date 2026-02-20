package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class AddPeerResponseSerializer implements MessageSerializer<CliRequests.AddPeerResponse> {
    public static final AddPeerResponseSerializer INSTANCE;

    static {
        INSTANCE = new AddPeerResponseSerializer();
    }

    private AddPeerResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.AddPeerResponse msg, MessageWriter writer) throws
            MessageMappingException {
        AddPeerResponseImpl message = (AddPeerResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeCollection("newPeersList", message.newPeersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeCollection("oldPeersList", message.oldPeersList(), MessageCollectionItemType.STRING);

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
