package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ChangePeersAndLearnersResponseSerializationFactory implements MessageSerializationFactory<CliRequests.ChangePeersAndLearnersResponse> {
    private final RaftMessagesFactory messageFactory;

    public ChangePeersAndLearnersResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ChangePeersAndLearnersResponse> createDeserializer() {
        return new ChangePeersAndLearnersResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ChangePeersAndLearnersResponse> createSerializer() {
        return ChangePeersAndLearnersResponseSerializer.INSTANCE;
    }
}
