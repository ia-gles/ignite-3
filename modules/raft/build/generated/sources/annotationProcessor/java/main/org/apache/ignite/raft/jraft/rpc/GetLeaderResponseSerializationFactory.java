package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetLeaderResponseSerializationFactory implements MessageSerializationFactory<CliRequests.GetLeaderResponse> {
    private final RaftMessagesFactory messageFactory;

    public GetLeaderResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.GetLeaderResponse> createDeserializer() {
        return new GetLeaderResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.GetLeaderResponse> createSerializer() {
        return GetLeaderResponseSerializer.INSTANCE;
    }
}
