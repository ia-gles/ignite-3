package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class AddPeerResponseSerializationFactory implements MessageSerializationFactory<CliRequests.AddPeerResponse> {
    private final RaftMessagesFactory messageFactory;

    public AddPeerResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.AddPeerResponse> createDeserializer() {
        return new AddPeerResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.AddPeerResponse> createSerializer() {
        return AddPeerResponseSerializer.INSTANCE;
    }
}
