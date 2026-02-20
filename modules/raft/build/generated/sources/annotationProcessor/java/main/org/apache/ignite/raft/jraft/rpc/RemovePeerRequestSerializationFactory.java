package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class RemovePeerRequestSerializationFactory implements MessageSerializationFactory<CliRequests.RemovePeerRequest> {
    private final RaftMessagesFactory messageFactory;

    public RemovePeerRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.RemovePeerRequest> createDeserializer() {
        return new RemovePeerRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.RemovePeerRequest> createSerializer() {
        return RemovePeerRequestSerializer.INSTANCE;
    }
}
