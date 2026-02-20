package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class TimeoutNowRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.TimeoutNowRequest> {
    private final RaftMessagesFactory messageFactory;

    public TimeoutNowRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.TimeoutNowRequest> createDeserializer() {
        return new TimeoutNowRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.TimeoutNowRequest> createSerializer() {
        return TimeoutNowRequestSerializer.INSTANCE;
    }
}
