package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ChangePeersAndLearnersAsyncResponseSerializationFactory implements MessageSerializationFactory<CliRequests.ChangePeersAndLearnersAsyncResponse> {
    private final RaftMessagesFactory messageFactory;

    public ChangePeersAndLearnersAsyncResponseSerializationFactory(
            RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ChangePeersAndLearnersAsyncResponse> createDeserializer(
            ) {
        return new ChangePeersAndLearnersAsyncResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ChangePeersAndLearnersAsyncResponse> createSerializer() {
        return ChangePeersAndLearnersAsyncResponseSerializer.INSTANCE;
    }
}
