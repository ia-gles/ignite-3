package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ErrorResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.ErrorResponse> {
    private final RaftMessagesFactory messageFactory;

    public ErrorResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.ErrorResponse> createDeserializer() {
        return new ErrorResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.ErrorResponse> createSerializer() {
        return ErrorResponseSerializer.INSTANCE;
    }
}
