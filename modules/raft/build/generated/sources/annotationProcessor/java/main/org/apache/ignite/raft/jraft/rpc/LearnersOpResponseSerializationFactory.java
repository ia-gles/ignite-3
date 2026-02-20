package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class LearnersOpResponseSerializationFactory implements MessageSerializationFactory<CliRequests.LearnersOpResponse> {
    private final RaftMessagesFactory messageFactory;

    public LearnersOpResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.LearnersOpResponse> createDeserializer() {
        return new LearnersOpResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.LearnersOpResponse> createSerializer() {
        return LearnersOpResponseSerializer.INSTANCE;
    }
}
