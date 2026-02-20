package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class LocalSnapshotPbMetaSerializationFactory implements MessageSerializationFactory<LocalStorageOutter.LocalSnapshotPbMeta> {
    private final RaftMessagesFactory messageFactory;

    public LocalSnapshotPbMetaSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalStorageOutter.LocalSnapshotPbMeta> createDeserializer() {
        return new LocalSnapshotPbMetaDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalStorageOutter.LocalSnapshotPbMeta> createSerializer() {
        return LocalSnapshotPbMetaSerializer.INSTANCE;
    }
}
