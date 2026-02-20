package org.apache.ignite.raft.jraft.rpc;

import java.lang.Class;
import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageMappingException;
import org.apache.ignite.internal.network.serialization.MessageReader;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

class SubscriptionLeaderChangeRequestDeserializer implements MessageDeserializer<CliRequests.SubscriptionLeaderChangeRequest> {
    private final SubscriptionLeaderChangeRequestBuilder msg;

    SubscriptionLeaderChangeRequestDeserializer(RaftMessagesFactory messageFactory) {
        this.msg = messageFactory.subscriptionLeaderChangeRequest();
    }

    @Override
    public Class<CliRequests.SubscriptionLeaderChangeRequest> klass() {
        return CliRequests.SubscriptionLeaderChangeRequest.class;
    }

    @Override
    public CliRequests.SubscriptionLeaderChangeRequest getMessage() {
        return msg.build();
    }

    @Override
    public boolean readMessage(MessageReader reader) throws MessageMappingException {
        if (!reader.beforeMessageRead()) {
            return false;
        }

        switch (reader.state()) {
            case 0: {
                byte[] tmp = reader.readByteArray("groupIdByteArray");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.groupIdByteArray(tmp);
                reader.incrementState();
            }
            // Falls through
            case 1: {
                boolean tmp = reader.readBoolean("subscribe");

                if (!reader.isLastRead()) {
                    return false;
                }

                msg.subscribe(tmp);
                reader.incrementState();
            }
            // Falls through
        }

        return reader.afterMessageRead(CliRequests.SubscriptionLeaderChangeRequest.class);
    }
}
