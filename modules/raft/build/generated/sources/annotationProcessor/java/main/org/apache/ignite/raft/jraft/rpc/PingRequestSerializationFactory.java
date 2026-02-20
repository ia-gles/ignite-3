package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class PingRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.PingRequest> {
    private final RaftMessagesFactory messageFactory;

    public PingRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.PingRequest> createDeserializer() {
        return new PingRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.PingRequest> createSerializer() {
        return PingRequestSerializer.INSTANCE;
    }
}
