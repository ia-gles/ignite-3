package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class TransferLeaderRequestSerializationFactory implements MessageSerializationFactory<CliRequests.TransferLeaderRequest> {
    private final RaftMessagesFactory messageFactory;

    public TransferLeaderRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.TransferLeaderRequest> createDeserializer() {
        return new TransferLeaderRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.TransferLeaderRequest> createSerializer() {
        return TransferLeaderRequestSerializer.INSTANCE;
    }
}
