package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class RemoveLearnersRequestSerializer implements MessageSerializer<CliRequests.RemoveLearnersRequest> {
    public static final RemoveLearnersRequestSerializer INSTANCE;

    static {
        INSTANCE = new RemoveLearnersRequestSerializer();
    }

    private RemoveLearnersRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.RemoveLearnersRequest msg, MessageWriter writer) throws
            MessageMappingException {
        RemoveLearnersRequestImpl message = (RemoveLearnersRequestImpl) msg;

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
                boolean written = writer.writeCollection("learnersList", message.learnersList(), MessageCollectionItemType.STRING);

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
