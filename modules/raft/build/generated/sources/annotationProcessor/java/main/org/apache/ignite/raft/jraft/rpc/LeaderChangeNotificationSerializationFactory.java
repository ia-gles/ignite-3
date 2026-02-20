package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class LeaderChangeNotificationSerializationFactory implements MessageSerializationFactory<CliRequests.LeaderChangeNotification> {
    private final RaftMessagesFactory messageFactory;

    public LeaderChangeNotificationSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.LeaderChangeNotification> createDeserializer() {
        return new LeaderChangeNotificationDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.LeaderChangeNotification> createSerializer() {
        return LeaderChangeNotificationSerializer.INSTANCE;
    }
}
