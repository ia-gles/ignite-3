package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SubscriptionLeaderChangeRequestSerializer implements MessageSerializer<CliRequests.SubscriptionLeaderChangeRequest> {
    public static final SubscriptionLeaderChangeRequestSerializer INSTANCE;

    static {
        INSTANCE = new SubscriptionLeaderChangeRequestSerializer();
    }

    private SubscriptionLeaderChangeRequestSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.SubscriptionLeaderChangeRequest msg,
            MessageWriter writer) throws MessageMappingException {
        SubscriptionLeaderChangeRequestImpl message = (SubscriptionLeaderChangeRequestImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 2)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        switch (writer.state()) {
            case 0: {
                boolean written = writer.writeByteArray("groupIdByteArray", message.groupIdByteArray());

                if (!written) {
                    return false;
                }

                writer.incrementState();
            }
            // Falls through
            case 1: {
                boolean written = writer.writeBoolean("subscribe", message.subscribe());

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
