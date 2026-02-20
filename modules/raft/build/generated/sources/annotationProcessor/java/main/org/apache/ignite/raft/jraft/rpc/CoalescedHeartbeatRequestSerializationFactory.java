package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class CoalescedHeartbeatRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.CoalescedHeartbeatRequest> {
    private final RaftMessagesFactory messageFactory;

    public CoalescedHeartbeatRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.CoalescedHeartbeatRequest> createDeserializer() {
        return new CoalescedHeartbeatRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.CoalescedHeartbeatRequest> createSerializer() {
        return CoalescedHeartbeatRequestSerializer.INSTANCE;
    }
}
