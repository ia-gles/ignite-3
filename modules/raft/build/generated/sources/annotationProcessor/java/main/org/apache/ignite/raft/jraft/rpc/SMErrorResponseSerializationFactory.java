package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class SMErrorResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.SMErrorResponse> {
    private final RaftMessagesFactory messageFactory;

    public SMErrorResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.SMErrorResponse> createDeserializer() {
        return new SMErrorResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.SMErrorResponse> createSerializer() {
        return SMErrorResponseSerializer.INSTANCE;
    }
}
