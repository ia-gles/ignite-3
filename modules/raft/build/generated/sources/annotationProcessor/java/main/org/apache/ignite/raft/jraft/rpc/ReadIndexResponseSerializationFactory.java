package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ReadIndexResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.ReadIndexResponse> {
    private final RaftMessagesFactory messageFactory;

    public ReadIndexResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.ReadIndexResponse> createDeserializer() {
        return new ReadIndexResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.ReadIndexResponse> createSerializer() {
        return ReadIndexResponseSerializer.INSTANCE;
    }
}
