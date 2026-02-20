package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ResetLearnersRequestSerializationFactory implements MessageSerializationFactory<CliRequests.ResetLearnersRequest> {
    private final RaftMessagesFactory messageFactory;

    public ResetLearnersRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ResetLearnersRequest> createDeserializer() {
        return new ResetLearnersRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ResetLearnersRequest> createSerializer() {
        return ResetLearnersRequestSerializer.INSTANCE;
    }
}
