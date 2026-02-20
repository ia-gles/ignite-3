package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class SubscriptionLeaderChangeRequestAcknowledgeSerializationFactory implements MessageSerializationFactory<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> {
    private final RaftMessagesFactory messageFactory;

    public SubscriptionLeaderChangeRequestAcknowledgeSerializationFactory(
            RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> createDeserializer(
            ) {
        return new SubscriptionLeaderChangeRequestAcknowledgeDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.SubscriptionLeaderChangeRequestAcknowledge> createSerializer(
            ) {
        return SubscriptionLeaderChangeRequestAcknowledgeSerializer.INSTANCE;
    }
}
