package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class RemoveLearnersRequestSerializationFactory implements MessageSerializationFactory<CliRequests.RemoveLearnersRequest> {
    private final RaftMessagesFactory messageFactory;

    public RemoveLearnersRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.RemoveLearnersRequest> createDeserializer() {
        return new RemoveLearnersRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.RemoveLearnersRequest> createSerializer() {
        return RemoveLearnersRequestSerializer.INSTANCE;
    }
}
