package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ChangePeersAndLearnersRequestSerializationFactory implements MessageSerializationFactory<CliRequests.ChangePeersAndLearnersRequest> {
    private final RaftMessagesFactory messageFactory;

    public ChangePeersAndLearnersRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ChangePeersAndLearnersRequest> createDeserializer() {
        return new ChangePeersAndLearnersRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ChangePeersAndLearnersRequest> createSerializer() {
        return ChangePeersAndLearnersRequestSerializer.INSTANCE;
    }
}
