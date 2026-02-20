package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class SnapshotRequestSerializationFactory implements MessageSerializationFactory<CliRequests.SnapshotRequest> {
    private final RaftMessagesFactory messageFactory;

    public SnapshotRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<CliRequests.SnapshotRequest> createDeserializer() {
        return new SnapshotRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<CliRequests.SnapshotRequest> createSerializer() {
        return SnapshotRequestSerializer.INSTANCE;
    }
}
