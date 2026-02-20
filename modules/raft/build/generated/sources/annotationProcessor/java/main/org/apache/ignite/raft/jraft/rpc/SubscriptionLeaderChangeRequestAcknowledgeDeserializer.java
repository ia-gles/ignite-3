package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class SubscriptionLeaderChangeRequestAcknowledgeDeserializer implements MessageDeserializer<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> {
    private final SubscriptionLeaderChangeRequestAcknowledgeBuilder msg;

    SubscriptionLeaderChangeRequestAcknowledgeDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.subscriptionLeaderChangeRequestAcknowledge();
    }

    @Override
    public Class<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> klass() {
        return CliRequests.SubscriptionLeaderChangeRequestAcknowledge.class;
    }

    @Override
    public CliRequests.SubscriptionLeaderChangeRequestAcknowledge getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        return reader.afterMessageRead(CliRequests.SubscriptionLeaderChangeRequestAcknowledge.class);
    }
}
