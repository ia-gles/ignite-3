package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class RequestVoteResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.RequestVoteResponse> {
    private final RaftMessagesFactory messageFactory;

    public RequestVoteResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.RequestVoteResponse> createDeserializer() {
        return new RequestVoteResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.RequestVoteResponse> createSerializer() {
        return RequestVoteResponseSerializer.INSTANCE;
    }
}
