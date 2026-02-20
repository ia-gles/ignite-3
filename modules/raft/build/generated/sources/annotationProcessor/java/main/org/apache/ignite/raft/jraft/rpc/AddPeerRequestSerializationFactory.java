package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class AddPeerRequestSerializationFactory implements MessageSerializationFactory<CliRequests.AddPeerRequest> {
    private final RaftMessagesFactory messageFactory;

    public AddPeerRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.AddPeerRequest> createDeserializer() {
        return new AddPeerRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.AddPeerRequest> createSerializer() {
        return AddPeerRequestSerializer.INSTANCE;
    }
}
