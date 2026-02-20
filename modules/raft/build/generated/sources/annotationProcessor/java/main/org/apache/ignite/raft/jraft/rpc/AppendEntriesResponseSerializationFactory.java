package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class AppendEntriesResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.AppendEntriesResponse> {
    private final RaftMessagesFactory messageFactory;

    public AppendEntriesResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.AppendEntriesResponse> createDeserializer() {
        return new AppendEntriesResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.AppendEntriesResponse> createSerializer() {
        return AppendEntriesResponseSerializer.INSTANCE;
    }
}
