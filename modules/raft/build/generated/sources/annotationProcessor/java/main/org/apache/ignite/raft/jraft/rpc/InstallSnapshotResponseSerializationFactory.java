package org.apache.ignite.raft.jraft.rpc;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class InstallSnapshotResponseSerializationFactory implements MessageSerializationFactory<RpcRequests.InstallSnapshotResponse> {
    private final RaftMessagesFactory messageFactory;

    public InstallSnapshotResponseSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RpcRequests.InstallSnapshotResponse> createDeserializer() {
        return new InstallSnapshotResponseDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RpcRequests.InstallSnapshotResponse> createSerializer() {
        return InstallSnapshotResponseSerializer.INSTANCE;
    }
}
