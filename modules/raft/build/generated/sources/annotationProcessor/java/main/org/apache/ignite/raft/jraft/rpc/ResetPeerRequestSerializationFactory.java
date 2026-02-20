package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ResetPeerRequestSerializationFactory implements MessageSerializationFactory<CliRequests.ResetPeerRequest> {
    private final RaftMessagesFactory messageFactory;

    public ResetPeerRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ResetPeerRequest> createDeserializer() {
        return new ResetPeerRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ResetPeerRequest> createSerializer() {
        return ResetPeerRequestSerializer.INSTANCE;
    }
}
