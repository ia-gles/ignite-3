package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class TimeoutNowResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.TimeoutNowResponse> {
    private final RaftMessagesFactory messageFactory;

    public TimeoutNowResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.TimeoutNowResponse> createDeserializer() {
        return new TimeoutNowResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.TimeoutNowResponse> createSerializer() {
        return TimeoutNowResponseSerializer.INSTANCE;
    }
}
