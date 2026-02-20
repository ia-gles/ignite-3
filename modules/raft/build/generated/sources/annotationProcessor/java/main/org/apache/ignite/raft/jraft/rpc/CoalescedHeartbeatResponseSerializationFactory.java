package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class CoalescedHeartbeatResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.CoalescedHeartbeatResponse> {
    private final RaftMessagesFactory messageFactory;

    public CoalescedHeartbeatResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.CoalescedHeartbeatResponse> createDeserializer() {
        return new CoalescedHeartbeatResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.CoalescedHeartbeatResponse> createSerializer() {
        return CoalescedHeartbeatResponseSerializer.INSTANCE;
    }
}
