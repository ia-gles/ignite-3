package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class ChangePeersAndLearnersAsyncResponseSerializer implements MessageSerializer<CliRequests.ChangePeersAndLearnersAsyncResponse> {
    public static final ChangePeersAndLearnersAsyncResponseSerializer INSTANCE;

    static {
        INSTANCE = new ChangePeersAndLearnersAsyncResponseSerializer();
    }

    private ChangePeersAndLearnersAsyncResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.ChangePeersAndLearnersAsyncResponse msg,
            MessageWriter writer) throws MessageMappingException {
        ChangePeersAndLearnersAsyncResponseImpl message = (ChangePeersAndLearnersAsyncResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 4)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeCollection("newLearnersList", message.newLearnersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeCollection("newPeersList", message.newPeersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 2: {
                boolean written = writer.writeCollection("oldLearnersList", message.oldLearnersList(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 3: {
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
