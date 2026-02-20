package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetFileResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.GetFileResponse> {
    private final RaftMessagesFactory messageFactory;

    public GetFileResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.GetFileResponse> createDeserializer() {
        return new GetFileResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.GetFileResponse> createSerializer() {
        return GetFileResponseSerializer.INSTANCE;
    }
}
