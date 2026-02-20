package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class RequestVoteRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.RequestVoteRequest> {
    private final RaftMessagesFactory messageFactory;

    public RequestVoteRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.RequestVoteRequest> createDeserializer() {
        return new RequestVoteRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.RequestVoteRequest> createSerializer() {
        return RequestVoteRequestSerializer.INSTANCE;
    }
}
