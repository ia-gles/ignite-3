package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class LearnersOpResponseSerializer implements MessageSerializer<CliRequests.LearnersOpResponse> {
    public static final LearnersOpResponseSerializer INSTANCE;

    static {
        INSTANCE = new LearnersOpResponseSerializer();
    }

    private LearnersOpResponseSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.LearnersOpResponse msg, MessageWriter writer) throws
            MessageMappingException {
        LearnersOpResponseImpl message = (LearnersOpResponseImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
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
                boolean written = writer.writeCollection("oldLearnersList", message.oldLearnersList(), MessageCollectionItemType.STRING);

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
