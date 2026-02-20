package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class AddLearnersRequestSerializationFactory implements MessageSerializationFactory<CliRequests.AddLearnersRequest> {
    private final RaftMessagesFactory messageFactory;

    public AddLearnersRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.AddLearnersRequest> createDeserializer() {
        return new AddLearnersRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.AddLearnersRequest> createSerializer() {
        return AddLearnersRequestSerializer.INSTANCE;
    }
}
