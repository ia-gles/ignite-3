package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetPeersResponseSerializationFactory implements MessageSerializationFactory<CliRequests.GetPeersResponse> {
    private final RaftMessagesFactory messageFactory;

    public GetPeersResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.GetPeersResponse> createDeserializer() {
        return new GetPeersResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.GetPeersResponse> createSerializer() {
        return GetPeersResponseSerializer.INSTANCE;
    }
}
