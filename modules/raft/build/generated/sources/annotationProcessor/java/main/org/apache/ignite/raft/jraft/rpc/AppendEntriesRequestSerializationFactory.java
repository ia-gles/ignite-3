package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class AppendEntriesRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.AppendEntriesRequest> {
    private final RaftMessagesFactory messageFactory;

    public AppendEntriesRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.AppendEntriesRequest> createDeserializer() {
        return new AppendEntriesRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.AppendEntriesRequest> createSerializer() {
        return AppendEntriesRequestSerializer.INSTANCE;
    }
}
