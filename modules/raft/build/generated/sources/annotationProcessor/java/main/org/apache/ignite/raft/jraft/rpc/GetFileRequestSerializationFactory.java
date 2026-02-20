package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class GetFileRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.GetFileRequest> {
    private final RaftMessagesFactory messageFactory;

    public GetFileRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.GetFileRequest> createDeserializer() {
        return new GetFileRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.GetFileRequest> createSerializer() {
        return GetFileRequestSerializer.INSTANCE;
    }
}
