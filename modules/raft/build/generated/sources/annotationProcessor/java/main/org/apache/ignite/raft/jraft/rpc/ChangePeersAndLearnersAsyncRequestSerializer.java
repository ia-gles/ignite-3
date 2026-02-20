package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ChangePeersAndLearnersAsyncRequestSerializer implements MessageSerializer<CliRequests.ChangePeersAndLearnersAsyncRequest> {
    public static final ChangePeersAndLearnersAsyncRequestSerializer INSTANCE;

    static {
        INSTANCE = new ChangePeersAndLearnersAsyncRequestSerializer();
    }

    private ChangePeersAndLearnersAsyncRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.ChangePeersAndLearnersAsyncRequest msg,
            MessageWriter writer) throws MessageMappingException {
        ChangePeersAndLearnersAsyncRequestImpl message = (ChangePeersAndLearnersAsyncRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 5)) {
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
                boolean written = writer.writeCollection("newLearnersList", message.newLearnersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
                boolean written = writer.writeCollection("newPeersList", message.newPeersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 4: {
                boolean written = writer.writeBoxedLong("term", message.term());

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
