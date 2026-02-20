package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class SnapshotMetaSerializationFactory implements MessageSerializationFactory<RaftOutter.SnapshotMeta> {
    private final RaftMessagesFactory messageFactory;

    public SnapshotMetaSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<RaftOutter.SnapshotMeta> createDeserializer() {
        return new SnapshotMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<RaftOutter.SnapshotMeta> createSerializer() {
        return SnapshotMetaSerializer.INSTANCE;
    }
}
