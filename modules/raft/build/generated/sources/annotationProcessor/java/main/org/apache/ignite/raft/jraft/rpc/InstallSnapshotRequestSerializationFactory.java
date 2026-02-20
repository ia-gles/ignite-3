package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class InstallSnapshotRequestSerializationFactory implements MessageSerializationFactory<RpcRequests.InstallSnapshotRequest> {
    private final RaftMessagesFactory messageFactory;

    public InstallSnapshotRequestSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.InstallSnapshotRequest> createDeserializer() {
        return new InstallSnapshotRequestDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.InstallSnapshotRequest> createSerializer() {
        return InstallSnapshotRequestSerializer.INSTANCE;
    }
}
