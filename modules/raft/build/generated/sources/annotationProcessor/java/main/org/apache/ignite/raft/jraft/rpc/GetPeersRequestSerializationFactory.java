package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetPeersRequestSerializationFactory implements MessageSerializationFactory<CliRequests.GetPeersRequest> {
    private final RaftMessagesFactory messageFactory;

    public GetPeersRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.GetPeersRequest> createDeserializer() {
        return new GetPeersRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.GetPeersRequest> createSerializer() {
        return GetPeersRequestSerializer.INSTANCE;
    }
}
