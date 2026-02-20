package org.apache.ignite.raft.jraft.entity;

import java.lang.Override;
import org.apache.ignite.internal.network.serialization.MessageDeserializer;
import org.apache.ignite.internal.network.serialization.MessageSerializationFactory;
import org.apache.ignite.internal.network.serialization.MessageSerializer;
import org.apache.ignite.raft.jraft.RaftMessagesFactory;

public class FileSerializationFactory implements MessageSerializationFactory<LocalStorageOutter.LocalSnapshotPbMeta.File> {
    private final RaftMessagesFactory messageFactory;

    public FileSerializationFactory(RaftMessagesFactory messageFactory) {
        this.messageFactory = messageFactory;
    }

    @Override
    public MessageDeserializer<LocalStorageOutter.LocalSnapshotPbMeta.File> createDeserializer() {
        return new FileDeserializer(messageFactory);
    }

    @Override
    public MessageSerializer<LocalStorageOutter.LocalSnapshotPbMeta.File> createSerializer() {
        return FileSerializer.INSTANCE;
    }
}
