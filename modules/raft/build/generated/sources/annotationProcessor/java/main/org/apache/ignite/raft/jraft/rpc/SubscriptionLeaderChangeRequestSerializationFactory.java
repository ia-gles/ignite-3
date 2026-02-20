package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class SubscriptionLeaderChangeRequestSerializationFactory implements MessageSerializationFactory<CliRequests.SubscriptionLeaderChangeRequest> {
    private final RaftMessagesFactory messageFactory;

    public SubscriptionLeaderChangeRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.SubscriptionLeaderChangeRequest> createDeserializer() {
        return new SubscriptionLeaderChangeRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.SubscriptionLeaderChangeRequest> createSerializer() {
        return SubscriptionLeaderChangeRequestSerializer.INSTANCE;
    }
}
