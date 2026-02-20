package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.internal.network.serialization.MessageWriter;

class SubscriptionLeaderChangeRequestAcknowledgeSerializer implements MessageSerializer<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> {
    public static final SubscriptionLeaderChangeRequestAcknowledgeSerializer INSTANCE;

    static {
        INSTANCE = new SubscriptionLeaderChangeRequestAcknowledgeSerializer();
    }

    private SubscriptionLeaderChangeRequestAcknowledgeSerializer() {
    }

    @Override
    public boolean writeMessage(CliRequests.SubscriptionLeaderChangeRequestAcknowledge msg,
            MessageWriter writer) throws MessageMappingException {
        SubscriptionLeaderChangeRequestAcknowledgeImpl message = (SubscriptionLeaderChangeRequestAcknowledgeImpl) msg;

        if (!writer.isHeaderWritten()) {
            if (!writer.writeHeader(message.groupType(), message.messageType(), (byte) 0)) {
                return false;
            }
            writer.onHeaderWritten();
        }

        return true;
    }
}
