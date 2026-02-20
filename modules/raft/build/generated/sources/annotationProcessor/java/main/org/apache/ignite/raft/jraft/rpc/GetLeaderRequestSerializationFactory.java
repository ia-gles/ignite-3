package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetLeaderRequestSerializationFactory implements MessageSerializationFactory<CliRequests.GetLeaderRequest> {
    private final RaftMessagesFactory messageFactory;

    public GetLeaderRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.GetLeaderRequest> createDeserializer() {
        return new GetLeaderRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.GetLeaderRequest> createSerializer() {
        return GetLeaderRequestSerializer.INSTANCE;
    }
}
