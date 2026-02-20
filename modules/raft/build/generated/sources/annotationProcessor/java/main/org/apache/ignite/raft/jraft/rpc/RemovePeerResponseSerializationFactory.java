package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class RemovePeerResponseSerializationFactory implements MessageSerializationFactory<CliRequests.RemovePeerResponse> {
    private final RaftMessagesFactory messageFactory;

    public RemovePeerResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.RemovePeerResponse> createDeserializer() {
        return new RemovePeerResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.RemovePeerResponse> createSerializer() {
        return RemovePeerResponseSerializer.INSTANCE;
    }
}
