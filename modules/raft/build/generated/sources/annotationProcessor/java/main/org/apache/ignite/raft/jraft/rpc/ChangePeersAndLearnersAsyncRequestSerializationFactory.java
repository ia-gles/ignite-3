package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class ChangePeersAndLearnersAsyncRequestSerializationFactory implements MessageSerializationFactory<CliRequests.ChangePeersAndLearnersAsyncRequest> {
    private final RaftMessagesFactory messageFactory;

    public ChangePeersAndLearnersAsyncRequestSerializationFactory(
            RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.ChangePeersAndLearnersAsyncRequest> createDeserializer(
            ) {
        return new ChangePeersAndLearnersAsyncRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.ChangePeersAndLearnersAsyncRequest> createSerializer() {
        return ChangePeersAndLearnersAsyncRequestSerializer.INSTANCE;
    }
}
