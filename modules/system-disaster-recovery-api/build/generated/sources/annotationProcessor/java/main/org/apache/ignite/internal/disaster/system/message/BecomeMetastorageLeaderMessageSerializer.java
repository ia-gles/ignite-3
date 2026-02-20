package org.apache.ignite.internal.disaster.system.message;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageCollectionItemType;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class BecomeMetastorageLeaderMessageSerializer implements MessageSerializer<BecomeMetastorageLeaderMessage> {
    public static final BecomeMetastorageLeaderMessageSerializer INSTANCE;

    static {
        INSTANCE = new BecomeMetastorageLeaderMessageSerializer();
    }

    private BecomeMetastorageLeaderMessageSerializer() {
    }

    @Override
    public boolean writeMessage(BecomeMetastorageLeaderMessage msg, MessageWriter writer) throws
            MessageMappingException {
        BecomeMetastorageLeaderMessageImpl message = (BecomeMetastorageLeaderMessageImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeSet("targetVotingSet", message.targetVotingSet(), MessageCollectionItemType.STRING);

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeLong("termBeforeChange", message.termBeforeChange());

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
