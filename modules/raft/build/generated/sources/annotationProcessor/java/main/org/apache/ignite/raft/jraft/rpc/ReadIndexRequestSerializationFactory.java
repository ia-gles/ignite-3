package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ReadIndexRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.ReadIndexRequest> {
    private final RaftMessagesFactory messageFactory;

    public ReadIndexRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.ReadIndexRequest> createDeserializer() {
        return new ReadIndexRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.ReadIndexRequest> createSerializer() {
        return ReadIndexRequestSerializer.INSTANCE;
    }
}
